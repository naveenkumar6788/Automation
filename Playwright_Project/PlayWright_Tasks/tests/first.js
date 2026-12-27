// import { chromium } from 'playwright';

//     (async () => {
//       const browser = await chromium.launch({ headless: false });
//       const page = await browser.newPage();

//       await page.goto("https://www.saucedemo.com/");
//       await page.locator("//input[@id='user-name']").fill('standard_user');
//       await page.locator("//input[@id='password']").fill('secret_sauce');
//       await page.locator("//input[@data-test='login-button']").click();
//       console.log("Chromium:", await page.title());

//       await browser.close();
//     })();

// chrome & Edge

import { chromium } from 'playwright';

(async () => {
  await Promise.all(
    ['chrome', 'msedge'].map(async (channel) => {
      const browser = await chromium.launch({ channel, headless: false });
      const page = await browser.newPage();

      await page.goto("https://www.saucedemo.com/");
      await page.locator("//input[@id='user-name']").fill('standard_user');
      await page.locator("//input[@id='password']").fill('secret_sauce');
      await page.locator("//input[@data-test='login-button']").click();
      console.log(channel, await page.title());

      await browser.close();
    })
  );
})();



//  all browsers


// import { chromium, firefox, webkit } from 'playwright';

// const browsers = [
//   { name: 'Chrome', type: chromium, options: { channel: 'chrome', headless: false } },
//   { name: 'Edge', type: chromium, options: { channel: 'msedge', headless: false } },
//   { name: 'Firefox', type: firefox, options: { headless: false } },
//   { name: 'WebKit', type: webkit, options: { headless: false } },
// ];

// (async () => {
//   await Promise.all(
//     browsers.map(async ({ name, type, options }) => {
//       const browser = await type.launch(options);
//       const page = await browser.newPage();

//       await page.goto("https://www.saucedemo.com/");
//       await page.locator("//input[@id='user-name']").fill('standard_user');
//       await page.locator("//input[@id='password']").fill('secret_sauce');
//       await page.locator("//input[@data-test='login-button']").click();
//       console.log(name, await page.title());

//       await browser.close();
//     })
//   );
// })();
