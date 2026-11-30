// Sinh app/src/main/assets/stories.json từ tools/stories_source.js
const fs = require('fs');
const path = require('path');
const { categories, stories } = require('./stories_source');

const catIds = new Set(categories.map(c => c.id));
const ids = new Set();
for (const s of stories) {
  if (ids.has(s.id)) throw new Error('Trùng id truyện ' + s.id);
  ids.add(s.id);
  if (!catIds.has(s.categoryId)) throw new Error('Sai categoryId ở truyện ' + s.title);
  if (!s.chapters.length) throw new Error('Truyện không có chương: ' + s.title);
  for (const k of ['coverStart', 'coverEnd']) if (!/^#[0-9A-Fa-f]{6}$/.test(s[k])) throw new Error('Sai màu ' + s.title);
}
const out = path.join(__dirname, '..', 'app', 'src', 'main', 'assets', 'stories.json');
fs.writeFileSync(out, JSON.stringify({ categories, stories }, null, 1), 'utf8');
const chapters = stories.reduce((n, s) => n + s.chapters.length, 0);
const words = stories.reduce((n, s) => n + s.chapters.reduce((m, c) => m + c.content.split(/\s+/).length, 0), 0);
console.log(`OK: ${categories.length} thể loại, ${stories.length} truyện, ${chapters} chương, ~${words} từ -> ${out}`);
