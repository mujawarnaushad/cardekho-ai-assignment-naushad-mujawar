const http = require('https');

const icons = [
  'piggy-bank', 'coins', 'money-bag', 'diamond',
  'gas-station', 'fuel', 'jerrycan', 'charging-station', 'infinity',
  'city', 'city-buildings', 'highway', 'road', 'family', 'carpool', 'suv', 'minivan', 'briefcase',
  'speedometer', 'shield', 'engine', 'sports-car', 'car-seat', 'sofa', 'maintenance', 'tools',
  'coupe', 'minibus', 'van'
];

async function checkUrl(url) {
  return new Promise((resolve) => {
    http.get(url, (res) => {
      resolve({ url, status: res.statusCode });
    }).on('error', () => resolve({ url, status: 500 }));
  });
}

async function main() {
  const results = [];
  for (const icon of icons) {
    const url = `https://img.icons8.com/fluency/96/${icon}.png`;
    const res = await checkUrl(url);
    results.push(res);
  }
  for (const icon of icons) {
    const url = `https://img.icons8.com/color/96/${icon}.png`;
    const res = await checkUrl(url);
    results.push(res);
  }
  
  const valid = results.filter(r => r.status === 200).map(r => r.url);
  console.log(JSON.stringify(valid, null, 2));
}

main();
