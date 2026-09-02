/**
 * CP Solutions Search App
 * Loads solutions data, always sorted in natural ascending order, with instant search, platform subfiltering, and silky smooth dark/light theme transitions.
 */

document.addEventListener('DOMContentLoaded', () => {
  let allSolutions = [];
  let filteredSolutions = [];
  let currentPlatform = 'all';
  let currentCategory = 'all';
  let currentLanguage = 'all';
  let searchQuery = '';

  const themeToggleBtn = document.getElementById('themeToggle');
  const searchInput = document.getElementById('searchInput');
  const clearSearchBtn = document.getElementById('clearSearch');
  const platformButtons = document.querySelectorAll('#platformFilter .pill');
  const languageFilter = document.getElementById('languageFilter');
  const subfiltersRow = document.getElementById('subfiltersRow');
  const subfilterLabel = document.getElementById('subfilterLabel');
  const subfilterPillGroup = document.getElementById('subfilterPillGroup');
  const tableBody = document.getElementById('tableBody');
  const resultsCount = document.getElementById('resultsCount');
  const emptyState = document.getElementById('emptyState');
  const loadingState = document.getElementById('loadingState');
  const resetFiltersBtn = document.getElementById('resetFiltersBtn');

  // Platform labels for subfilters
  const PLATFORM_SUBFILTER_LABELS = {
    leetcode: 'Difficulty:',
    codeforces: 'Division:',
    hackerrank: 'Topic:',
    codechef: 'Contest:'
  };

  // Platform SVG Icons (Official SVGs from Simple Icons)
  const PLATFORM_ICONS = {
    leetcode: `<svg class="platform-icon" viewBox="0 0 24 24" width="16" height="16" fill="#FFA116">
      <path d="M13.483 0a1.374 1.374 0 0 0-.961.438L7.116 6.226l-3.854 4.126a5.266 5.266 0 0 0-1.209 2.104 5.35 5.35 0 0 0-.125.513 5.527 5.527 0 0 0 .062 2.362 5.83 5.83 0 0 0 .349 1.017 5.938 5.938 0 0 0 1.271 1.818l4.277 4.193.039.038c2.248 2.165 5.852 2.133 8.063-.074l2.396-2.392c.54-.54.54-1.414.003-1.955a1.378 1.378 0 0 0-1.951-.003l-2.396 2.392a3.021 3.021 0 0 1-4.205.038l-.02-.019-4.276-4.193c-.652-.64-.972-1.469-.948-2.263a2.68 2.68 0 0 1 .066-.523 2.545 2.545 0 0 1 .619-1.164L9.13 8.114c1.058-1.134 3.204-1.27 4.43-.278l3.501 2.831c.593.48 1.461.387 1.94-.207a1.384 1.384 0 0 0-.207-1.943l-3.5-2.831c-.8-.647-1.766-1.045-2.774-1.202l2.015-2.158A1.384 1.384 0 0 0 13.483 0zm-2.866 12.815a1.38 1.38 0 0 0-1.38 1.382 1.38 1.38 0 0 0 1.38 1.382H20.79a1.38 1.38 0 0 0 1.38-1.382 1.38 1.38 0 0 0-1.38-1.382z"/>
    </svg>`,
    codeforces: `<svg class="platform-icon" viewBox="0 0 24 24" width="16" height="16">
      <rect x="2" y="9" width="4.5" height="13" rx="1.5" fill="#ffd234"/>
      <rect x="9.75" y="3" width="4.5" height="19" rx="1.5" fill="#318ce7"/>
      <rect x="17.5" y="13" width="4.5" height="9" rx="1.5" fill="#e93232"/>
    </svg>`,
    hackerrank: `<svg class="platform-icon" viewBox="0 0 24 24" width="16" height="16" fill="#00EA64">
      <path d="M0 0v24h24V0zm9.95 8.002h1.805c.061 0 .111.05.111.111v7.767c0 .061-.05.111-.11.111H9.95c-.061 0-.111-.05-.111-.11v-2.87H7.894v2.87c0 .06-.05.11-.11.11H5.976a.11.11 0 01-.11-.11V8.112c0-.06.05-.11.11-.11h1.806c.061 0 .11.05.11.11v2.869H9.84v-2.87c0-.06.05-.11.11-.11zm2.999 0h5.778c.061 0 .111.05.111.11v7.767a.11.11 0 01-.11.112h-5.78a.11.11 0 01-.11-.11V8.111c0-.06.05-.11.11-.11z"/>
    </svg>`,
    codechef: `<svg class="platform-icon" viewBox="0 0 24 24" width="16" height="16" fill="#d4a373">
      <path d="M11.2574.0039c-.37.0101-.7353.041-1.1003.095C9.6164.153 9.0766.4236 8.482.694c-.757.3244-1.5147.6486-2.2176.7027-1.1896.3785-1.568.919-1.8925 1.3516 0 .054-.054.1079-.054.1079-.4325.865-.4873 1.73-.325 2.5952.1621.5407.3786 1.0282.5408 1.5148.3785 1.0274.7578 2.0007.92 3.1362.1622.3244.3235.7571.4316 1.1897.2704.8651.542 1.8383 1.353 2.5952l.0057-.0028c.0175.0183.0301.0387.0482.0568.0072-.0036.0141-.0063.0213-.0099l-.0213-.5849c.6489-.9733 1.5673-1.6221 2.865-1.8925.5195-.1093 1.081-.1497 1.6625-.1278a8.7733 8.7733 0 0 1 1.7988.2357c1.4599.3785 2.595 1.1358 2.6492 1.7846.0273.3549.0398.6952.0326 1.0364-.001.064-.0046.1285-.007.193l.1362.0682c.075-.0375.1424-.107.2059-.1902.0008-.001.002-.002.0028-.0028.0018-.0023.0039-.0061.0057-.0085.0396-.0536.0747-.1236.1107-.1931.0188-.0377.0372-.0866.0554-.1292.2048-.4622.362-1.1536.538-1.9635.0541-.2703.1092-.4864.1633-.7027.4326-.9733 1.0266-1.8382 1.6213-2.6492.9733-1.3518 1.8928-2.5962 1.7846-4.0561-1.784-3.4608-4.2718-4.0017-5.5695-4.272-.2163-.0541-.3233-.0539-.4856-.108-1.3382-.2433-2.4945-.3953-3.6046-.3648zm5.0428 14.3788a9.8602 9.8602 0 0 0-.0326-.9824c-.0541-.703-1.1892-1.46-2.7032-1.8386-.588-.1336-1.1764-.2142-1.7448-.2356-.539-.0137-1.0657.0248-1.5546.1277-1.2436.2704-2.2162.9193-2.811 1.8925l.0511 1.431c.6672-.3558 1.7326-.8747 3.139-.9994.0662-.0059.1368-.0059.2044-.0099.1177-.013.2667-.044.4444-.044 1.6075 0 3.2682.5336 4.8767 1.6483.039-.2744.0611-.549.071-.8234l.044.0227c.0028-.0622.0143-.1268.0156-.1888z"/>
    </svg>`
  };

  // Theme Management
  function updateThemeUI(theme) {
    document.documentElement.setAttribute('data-theme', theme);
  }

  function initTheme() {
    const saved = localStorage.getItem('theme');
    const prefersDark = window.matchMedia('(prefers-color-scheme: dark)').matches;
    const current = saved || (prefersDark ? 'dark' : 'light');
    updateThemeUI(current);

    if (themeToggleBtn) {
      themeToggleBtn.addEventListener('click', () => {
        const activeTheme = document.documentElement.getAttribute('data-theme') || 'dark';
        const newTheme = activeTheme === 'dark' ? 'light' : 'dark';
        localStorage.setItem('theme', newTheme);
        updateThemeUI(newTheme);
      });
    }
  }

  // Load solutions dataset
  async function loadData() {
    try {
      const response = await fetch('./solutions.json');
      if (!response.ok) {
        throw new Error(`Failed to load solutions.json (${response.status})`);
      }
      const data = await response.json();
      allSolutions = data.solutions || [];

      // Hide loading state
      loadingState.classList.add('hidden');

      // Initial render & counts
      applyFilters();
    } catch (err) {
      console.error('Error loading data:', err);
      loadingState.innerHTML = `
        <div class="empty-icon">⚠️</div>
        <h3>Unable to load problem collection</h3>
        <p>Ensure <code>solutions.json</code> is generated by running <code>python scripts/build_data.py</code>.</p>
      `;
    }
  }

  function matchesQuery(item, query) {
    if (!query) return true;
    const titleMatch = (item.title || '').toLowerCase().includes(query);
    const idMatch = (item.id || '').toLowerCase().includes(query);
    const catMatch = (item.category || '').toLowerCase().includes(query);
    const fileMatch = (item.filename || '').toLowerCase().includes(query);
    const langMatch = (item.language || '').toLowerCase().includes(query);
    return titleMatch || idMatch || catMatch || fileMatch || langMatch;
  }

  function getCategoriesForPlatform(platform) {
    if (platform === 'all') return [];
    
    const cats = new Set();
    allSolutions.forEach(item => {
      if (item.platform === platform && item.category) {
        cats.add(item.category);
      }
    });

    if (platform === 'leetcode') {
      const order = ['Easy', 'Medium', 'Hard'];
      return Array.from(cats).sort((a, b) => {
        const ia = order.indexOf(a);
        const ib = order.indexOf(b);
        if (ia !== -1 && ib !== -1) return ia - ib;
        return a.localeCompare(b);
      });
    }

    return Array.from(cats).sort((a, b) => a.localeCompare(b, undefined, { numeric: true, sensitivity: 'base' }));
  }

  function renderSubfilters() {
    if (currentPlatform === 'all') {
      subfiltersRow.classList.add('hidden');
      subfilterPillGroup.innerHTML = '';
      return;
    }

    const categories = getCategoriesForPlatform(currentPlatform);
    if (categories.length === 0) {
      subfiltersRow.classList.add('hidden');
      return;
    }

    subfilterLabel.textContent = PLATFORM_SUBFILTER_LABELS[currentPlatform] || 'Category:';
    subfiltersRow.classList.remove('hidden');

    let pillsHtml = `
      <button class="pill subfilter-pill ${currentCategory === 'all' ? 'active' : ''}" data-category="all">
        <span>All</span>
        <span class="count" id="subcount-all">0</span>
      </button>
    `;

    categories.forEach(cat => {
      const isActive = currentCategory === cat;
      pillsHtml += `
        <button class="pill subfilter-pill ${isActive ? 'active' : ''}" data-category="${escapeHtml(cat)}">
          <span>${escapeHtml(cat)}</span>
          <span class="count" data-subcount-for="${escapeHtml(cat)}">0</span>
        </button>
      `;
    });

    subfilterPillGroup.innerHTML = pillsHtml;

    const subfilterButtons = subfilterPillGroup.querySelectorAll('.subfilter-pill');
    subfilterButtons.forEach(btn => {
      btn.addEventListener('click', () => {
        subfilterButtons.forEach(b => b.classList.remove('active'));
        btn.classList.add('active');
        currentCategory = btn.getAttribute('data-category');
        applyFilters();
      });
    });
  }

  function updatePlatformCounts() {
    const query = searchQuery.trim().toLowerCase();
    const platforms = ['all', 'leetcode', 'codeforces', 'hackerrank', 'codechef'];

    platforms.forEach(p => {
      const count = allSolutions.filter(item => {
        if (p !== 'all' && item.platform !== p) return false;
        if (currentLanguage !== 'all' && item.language !== currentLanguage) return false;
        if (!matchesQuery(item, query)) return false;
        return true;
      }).length;

      const countEl = document.getElementById(`count-${p}`);
      if (countEl) countEl.textContent = count;
    });
  }

  function updateSubfilterCounts() {
    if (currentPlatform === 'all') return;

    const query = searchQuery.trim().toLowerCase();

    // Total for this platform matching language and search
    const totalPlatformCount = allSolutions.filter(item => {
      if (item.platform !== currentPlatform) return false;
      if (currentLanguage !== 'all' && item.language !== currentLanguage) return false;
      if (!matchesQuery(item, query)) return false;
      return true;
    }).length;

    const allSubCountEl = document.getElementById('subcount-all');
    if (allSubCountEl) allSubCountEl.textContent = totalPlatformCount;

    // Individual categories
    const countEls = subfilterPillGroup.querySelectorAll('[data-subcount-for]');
    countEls.forEach(el => {
      const cat = el.getAttribute('data-subcount-for');
      const catCount = allSolutions.filter(item => {
        if (item.platform !== currentPlatform) return false;
        if (item.category !== cat) return false;
        if (currentLanguage !== 'all' && item.language !== currentLanguage) return false;
        if (!matchesQuery(item, query)) return false;
        return true;
      }).length;
      el.textContent = catCount;
    });
  }

  function naturalSortCompare(a, b) {
    // 1. Platform priority when viewing all platforms
    const platformOrder = { leetcode: 0, codeforces: 1, hackerrank: 2, codechef: 3 };
    const pA = platformOrder[a.platform] ?? 99;
    const pB = platformOrder[b.platform] ?? 99;
    if (pA !== pB) return pA - pB;

    // 2. LeetCode numeric problem number
    if (a.platform === 'leetcode' && b.platform === 'leetcode') {
      const numA = parseInt(a.id, 10) || 999999;
      const numB = parseInt(b.id, 10) || 999999;
      if (numA !== numB) return numA - numB;
    }

    // 3. Codeforces contest ID + Problem letter
    if (a.platform === 'codeforces' && b.platform === 'codeforces') {
      const matchA = (a.id || '').match(/^(\d+)([A-Za-z]\d*)$/);
      const matchB = (b.id || '').match(/^(\d+)([A-Za-z]\d*)$/);
      if (matchA && matchB) {
        const cA = parseInt(matchA[1], 10);
        const cB = parseInt(matchB[1], 10);
        if (cA !== cB) return cA - cB;
        return matchA[2].localeCompare(matchB[2]);
      }
    }

    // 4. HackerRank & CodeChef: Category first, then Natural Title (e.g. pe001, pe002, pe010)
    const catComp = (a.category || '').localeCompare(b.category || '');
    if (catComp !== 0) return catComp;

    return (a.title || '').localeCompare(b.title || '', undefined, { numeric: true, sensitivity: 'base' });
  }

  function applyFilters() {
    const query = searchQuery.trim().toLowerCase();

    // 1. Update counts dynamically
    updatePlatformCounts();
    updateSubfilterCounts();

    // 2. Filter solutions
    const filtered = allSolutions.filter(item => {
      // Platform filter
      if (currentPlatform !== 'all' && item.platform !== currentPlatform) {
        return false;
      }

      // Subfilter (Category / Division / Difficulty / Contest)
      if (currentPlatform !== 'all' && currentCategory !== 'all' && item.category !== currentCategory) {
        return false;
      }

      // Language filter
      if (currentLanguage !== 'all' && item.language !== currentLanguage) {
        return false;
      }

      // Search query filter
      if (!matchesQuery(item, query)) {
        return false;
      }

      return true;
    });

    // 3. Always sort ascending in natural order
    filteredSolutions = filtered.slice().sort(naturalSortCompare);

    render();
  }

  function render() {
    const count = filteredSolutions.length;
    const total = allSolutions.length;
    
    if (count === total) {
      resultsCount.textContent = `Showing all ${total} solutions`;
    } else {
      resultsCount.textContent = `Showing ${count} of ${total} solutions`;
    }

    if (count === 0) {
      tableBody.innerHTML = '';
      emptyState.classList.remove('hidden');
      return;
    }

    emptyState.classList.add('hidden');

    const rowsHtml = filteredSolutions.map((item, index) => {
      const platformIcon = PLATFORM_ICONS[item.platform] || '';
      const platformTitle = escapeHtml(item.platform_name);

      const titleLink = item.problem_url 
        ? `<a href="${item.problem_url}" target="_blank" rel="noopener noreferrer" class="problem-title-link" title="Open problem statement on ${platformTitle}">
             <span class="platform-icon-wrap" title="${platformTitle}">${platformIcon}</span>
             <span>${escapeHtml(item.title)}</span>
             <span class="external-arrow">↗</span>
           </a>`
        : `<span class="problem-title-plain">
             <span class="platform-icon-wrap" title="${platformTitle}">${platformIcon}</span>
             <span>${escapeHtml(item.title)}</span>
           </span>`;

      return `
        <tr>
          <td class="col-num">${index + 1}</td>
          <td class="col-title">${titleLink}</td>
          <td class="col-cat">${escapeHtml(item.category || '-')}</td>
          <td class="col-lang"><span class="lang-badge">${escapeHtml(item.language)}</span></td>
          <td class="col-links">
            <a href="${item.github_url}" target="_blank" rel="noopener noreferrer" class="solution-btn" title="View source code on GitHub">
              <span>Code</span> ↗
            </a>
          </td>
        </tr>
      `;
    }).join('');

    tableBody.innerHTML = rowsHtml;
  }

  function escapeHtml(text) {
    if (!text) return '';
    return text
      .replace(/&/g, '&amp;')
      .replace(/</g, '&lt;')
      .replace(/>/g, '&gt;')
      .replace(/"/g, '&quot;')
      .replace(/'/g, '&#039;');
  }

  // Event Listeners
  searchInput.addEventListener('input', (e) => {
    searchQuery = e.target.value;
    clearSearchBtn.style.display = searchQuery ? 'block' : 'none';
    applyFilters();
  });

  clearSearchBtn.addEventListener('click', () => {
    searchInput.value = '';
    searchQuery = '';
    clearSearchBtn.style.display = 'none';
    searchInput.focus();
    applyFilters();
  });

  platformButtons.forEach(btn => {
    btn.addEventListener('click', () => {
      platformButtons.forEach(b => b.classList.remove('active'));
      btn.classList.add('active');
      currentPlatform = btn.getAttribute('data-platform');
      currentCategory = 'all'; // Reset category when switching platform
      renderSubfilters();
      applyFilters();
    });
  });

  languageFilter.addEventListener('change', (e) => {
    currentLanguage = e.target.value;
    applyFilters();
  });

  resetFiltersBtn.addEventListener('click', () => {
    searchInput.value = '';
    searchQuery = '';
    clearSearchBtn.style.display = 'none';
    currentPlatform = 'all';
    currentCategory = 'all';
    currentLanguage = 'all';
    languageFilter.value = 'all';
    platformButtons.forEach(b => {
      b.classList.toggle('active', b.getAttribute('data-platform') === 'all');
    });
    renderSubfilters();
    applyFilters();
  });

  // Initialize Theme and Data
  initTheme();
  loadData();
});
