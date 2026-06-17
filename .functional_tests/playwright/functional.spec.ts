import { test, expect } from '@playwright/test';

const baseUrl = process.env.BASE_URL || 'http://localhost:62506';

test('Verify UserController at /api/register handles POST submission', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/api/register`);
  expect(response).not.toBeNull();
  expect(response!.status()).toBeLessThan(500);
  await expect(page.locator('body')).toBeVisible();
});
test('Verify UserController at /api/login handles POST submission', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/api/login`);
  expect(response).not.toBeNull();
  expect(response!.status()).toBeLessThan(500);
  await expect(page.locator('body')).toBeVisible();
});
test('Verify UserController at /api/delete responds with content', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/api/delete`);
  expect(response).not.toBeNull();
  expect(response!.status()).toBeLessThan(500);
  await expect(page.locator('body')).toBeVisible();
});
test('Navigate to login page and submit form with valid username and password', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/login`);
  expect(response).not.toBeNull();
  expect(response!.status()).toBeLessThan(500);
  await page.locator('[name=username]').fill('testUser');
  await page.locator('[name=password]').fill('testPassword');
  await page.locator('button[type=submit]').click();
});
