import {test,expect} from '@playwright/test';

test('login page',async({page})=>{

    await page.goto('https://www.saucedemo.com/');

    // enter user name and pasword
    await page.locator('#user-name').fill('standard_user');
    await page.locator('#password').fill('secret_sauce');
    // await page.locator('#login-button').click();


    // clear a text box
    await page.locator('#user-name').clear();

    // get the entered value
    const value=await page.locator('#user-name').inputValue();
    console.log(value);

    // 3. pressSequentially(): Type username letter by letter
    await page.locator('#user-name').pressSequentially('standard_user', { delay: 100 });

      // 5. isVisible(): Check if login button is visible on screen
    const vis = await page.locator('#login-button').isVisible();
    console.log(vis);

    // 6. isEnabled(): Check if login button is clickable/enabled
    const isBtnEnabled = await page.locator('#login-button').isEnabled();
    console.log(isBtnEnabled);

    // 7. press(): Submit the form by pressing the Enter key on password box
    await page.locator('#password').press('Enter');

    // Verify login success
    // await expect(page).toHaveURL('https://saucedemo.com');

})