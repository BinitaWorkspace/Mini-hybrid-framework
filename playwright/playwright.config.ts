 import { PlaywrightTestConfig } from '@playwright/test';
 const config: PlaywrightTestConfig = {
 testDir: './src/tests',
 timeout: 30_000,
 reporter: [['list'], ['allure-playwright']],
 use: {
 headless: true,
 viewport: { width: 1280, height: 720 },
 actionTimeout: 10_000,
 ignoreHTTPSErrors: true
 }
 };
 export default config;