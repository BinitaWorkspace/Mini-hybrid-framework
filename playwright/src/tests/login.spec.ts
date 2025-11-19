import { test, expect } from '@playwright/test';
import { LoginPage } from '../pages/LoginPage';
import { getConfig } from '../utils/config';

const cfg = getConfig();

test('Login flow - Playwright', async ({ page }) => {
	const login = new LoginPage(page);
	// navigate to the application's login page - config baseUrl includes trailing slash
	await login.goto(cfg.baseUrl + 'web/index.php/auth/login');
	await login.login(cfg.username || 'Admin', cfg.password || 'admin123');
	// assert a successful login indicator
	await expect(page).toHaveURL(/dashboard/);
});