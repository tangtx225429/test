document.getElementById('importBtn').addEventListener('click', async function() {
  const csv = document.getElementById('csv').value;
  const resp = await fetch('/api/import', {
    method: 'POST',
    headers: {'Content-Type': 'application/json'},
    body: JSON.stringify({csv})
  });
  if (!resp.ok) {
    document.getElementById('result').innerText = '导入失败';
    return;
  }
  const data = await resp.json();
  if (!Array.isArray(data) || data.length === 0) {
    document.getElementById('result').innerText = '无匹配选课记录';
    return;
  }
  let html = '<table border="1" cellpadding="4"><tr><th>学生ID</th><th>课程ID</th><th>课程名称</th><th>课程类型</th></tr>';
  for (const r of data) {
    html += `<tr><td>${r.studentId}</td><td>${r.courseId}</td><td>${r.courseName||''}</td><td>${r.courseType||''}</td></tr>`;
  }
  html += '</table>';
  document.getElementById('result').innerHTML = html;
});
