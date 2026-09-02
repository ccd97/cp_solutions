#!/usr/bin/env python3
"""
build_data.py
Scans competitive programming solutions in the repository and generates
a clean JSON index file for the GitHub Pages search application.
"""

import os
import re
import json
import argparse

REPO_BASE_URL = "https://github.com/ccd97/cp_solutions/blob/master"

LANG_MAP = {
    ".cpp": "C++",
    ".cc": "C++",
    ".cxx": "C++",
    ".c": "C",
    ".java": "Java",
    ".py": "Python",
    ".js": "JavaScript",
    ".ts": "TypeScript",
    ".go": "Go",
    ".rs": "Rust",
    ".cs": "C#"
}

PLATFORM_NAMES = {
    "leetcode": "LeetCode",
    "codeforces": "Codeforces",
    "hackerrank": "HackerRank",
    "codechef": "CodeChef"
}

def clean_title(slug):
    """Convert slug or kebab-case into readable Title Case."""
    words = slug.replace("-", " ").replace("_", " ").split()
    return " ".join(w.capitalize() for w in words)

def parse_solutions(repo_root):
    solutions = []
    
    for root, _, files in os.walk(repo_root):
        # Skip internal or test directories
        if any(x in root for x in [".git", ".github", "CP-test", ".gemini", "docs", "scripts"]):
            continue
            
        for filename in files:
            ext = os.path.splitext(filename)[1].lower()
            if ext not in LANG_MAP:
                continue
                
            full_path = os.path.join(root, filename)
            rel_path = os.path.relpath(full_path, repo_root).replace(os.sep, "/")
            parts = rel_path.split("/")
            platform_key = parts[0].lower()
            
            if platform_key not in PLATFORM_NAMES:
                continue
                
            platform_display = PLATFORM_NAMES[platform_key]
            lang = LANG_MAP.get(ext, ext[1:].upper())
            name_no_ext = os.path.splitext(filename)[0]
            
            # Read first few lines for potential metadata
            lines = []
            try:
                with open(full_path, "r", encoding="utf-8", errors="ignore") as f:
                    lines = [f.readline().strip() for _ in range(8)]
            except Exception:
                pass
                
            title = ""
            category = ""
            problem_url = ""
            problem_id = ""
            
            if platform_key == "leetcode":
                category = "Medium"  # default
                m = re.match(r"^(\d+)[-_](.+)$", name_no_ext)
                if m:
                    problem_id = str(int(m.group(1)))
                    slug = m.group(2)
                    title = f"{problem_id}. {clean_title(slug)}"
                    problem_url = f"https://leetcode.com/problems/{slug}/"
                else:
                    title = clean_title(name_no_ext)
                    
                # Check top lines for title / URL / difficulty override
                for line in lines:
                    m_num = re.match(r"^(?://|#)\s*(\d+)\.\s*(.+)$", line)
                    if m_num:
                        problem_id = m_num.group(1)
                        title = f"{problem_id}. {m_num.group(2).strip()}"
                    m_url = re.search(r"https?://leetcode\.com/problems/[^\s]+", line)
                    if m_url:
                        problem_url = m_url.group(0).rstrip("/") + "/"
                    m_diff = re.search(r"Difficulty:\s*(\w+)", line, re.IGNORECASE)
                    if m_diff:
                        category = m_diff.group(1).capitalize()
                        
            elif platform_key == "codeforces":
                category = parts[2] if len(parts) > 2 else parts[1]
                m_cf = re.match(r"^(\d+)([A-Za-z]\d*)$", name_no_ext)
                if m_cf:
                    c_id = m_cf.group(1)
                    p_idx = m_cf.group(2).upper()
                    problem_id = f"{c_id}{p_idx}"
                    title = f"CF {c_id}{p_idx}"
                    problem_url = f"https://codeforces.com/problemset/problem/{c_id}/{p_idx}"
                else:
                    problem_id = name_no_ext
                    title = f"CF {name_no_ext}"
                    
            elif platform_key == "hackerrank":
                raw_cats = parts[1:-1]
                if raw_cats and raw_cats[0] == "Practice":
                    raw_cats = raw_cats[1:]
                category = " / ".join(raw_cats).replace("-", " ") if raw_cats else "General"
                if "Project-Euler" in parts:
                    category = "Project Euler"
                    problem_url = f"https://www.hackerrank.com/contests/projecteuler/challenges/{name_no_ext}"
                else:
                    problem_url = f"https://www.hackerrank.com/challenges/{name_no_ext}/problem"
                problem_id = name_no_ext
                title = clean_title(name_no_ext)
                    
            elif platform_key == "codechef":
                contest = parts[1] if len(parts) > 1 else ""
                category = contest
                problem_id = name_no_ext
                title = name_no_ext
                if contest:
                    problem_url = f"https://www.codechef.com/{contest}/problems/{name_no_ext}"
                else:
                    problem_url = f"https://www.codechef.com/problems/{name_no_ext}"
                    
            github_url = f"{REPO_BASE_URL}/{rel_path}"
            
            solutions.append({
                "id": problem_id,
                "title": title,
                "platform": platform_key,
                "platform_name": platform_display,
                "category": category,
                "language": lang,
                "path": rel_path,
                "filename": filename,
                "github_url": github_url,
                "problem_url": problem_url
            })
            
    def natural_sort_key(item):
        platform = item["platform"]
        platform_order = {"leetcode": 0, "codeforces": 1, "hackerrank": 2, "codechef": 3}.get(platform, 99)
        
        # LeetCode numeric problem number
        if platform == "leetcode":
            num_match = re.match(r"^(\d+)", str(item.get("id", "")))
            num_val = int(num_match.group(1)) if num_match else 999999
            return (platform_order, num_val, item["title"])
            
        # Codeforces contest number + problem letter
        if platform == "codeforces":
            cf_match = re.match(r"^(\d+)([A-Za-z]\d*)", str(item.get("id", "")))
            if cf_match:
                cf_num = int(cf_match.group(1))
                cf_letter = cf_match.group(2).upper()
                return (platform_order, cf_num, cf_letter, item["title"])
            return (platform_order, 999999, item["title"])
            
        # HackerRank by category then natural title
        if platform == "hackerrank":
            pe_match = re.search(r"(\d+)", item.get("id", ""))
            pe_num = int(pe_match.group(1)) if pe_match else 0
            return (platform_order, item.get("category", ""), pe_num, item["title"])
            
        # CodeChef by contest then problem title
        if platform == "codechef":
            return (platform_order, item.get("category", ""), item["title"])
            
        return (platform_order, item["title"])

    solutions.sort(key=natural_sort_key)
    return solutions

def main():
    parser = argparse.ArgumentParser(description="Generate solutions.json for GitHub Pages.")
    parser.add_argument(
        "--output",
        "-o",
        default="docs/solutions.json",
        help="Path to output JSON file (default: docs/solutions.json)"
    )
    parser.add_argument(
        "--repo-dir",
        "-d",
        default=".",
        help="Repository root directory (default: .)"
    )
    args = parser.parse_args()

    print(f"Scanning solutions in: {os.path.abspath(args.repo_dir)}")
    solutions = parse_solutions(args.repo_dir)
    print(f"Found {len(solutions)} solutions.")
    
    # Counts by platform
    stats = {}
    lang_stats = {}
    for s in solutions:
        p = s["platform_name"]
        l = s["language"]
        stats[p] = stats.get(p, 0) + 1
        lang_stats[l] = lang_stats.get(l, 0) + 1
        
    print("Platform breakdown:", stats)
    print("Language breakdown:", lang_stats)
    
    output_dir = os.path.dirname(args.output)
    if output_dir and not os.path.exists(output_dir):
        os.makedirs(output_dir, exist_ok=True)
        
    output_data = {
        "total": len(solutions),
        "stats": stats,
        "languages": lang_stats,
        "solutions": solutions
    }
    
    with open(args.output, "w", encoding="utf-8") as f:
        json.dump(output_data, f, indent=2)
        
    print(f"Successfully generated {args.output} ({os.path.getsize(args.output):,} bytes)")

if __name__ == "__main__":
    main()
