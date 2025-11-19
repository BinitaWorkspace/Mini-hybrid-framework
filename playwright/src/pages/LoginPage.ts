import { Page } from '@playwright/test';
export class LoginPage {
	readonly page: Page;
	// resilient selectors to handle variations across target apps
	readonly usernameSelector = "input[name='username'], input#txtUsername, input#username";
	readonly passwordSelector = "input[name='password'], input#txtPassword, input#password";
	readonly loginBtn = "button[type=submit], button.login, input[type=submit]";
 constructor(page: Page) {
 this.page = page;
 }
	async goto(url: string) {
		await this.page.goto(url);
	}

	async login(username: string, password: string) {
		// wait for username field to be visible before filling
		await this.page.waitForSelector(this.usernameSelector, { state: 'visible', timeout: 10000 });
		await this.page.fill(this.usernameSelector, username);
		await this.page.fill(this.passwordSelector, password);
		await Promise.all([
			this.page.waitForNavigation({ waitUntil: 'networkidle' }),
			this.page.click(this.loginBtn),
		]);
	}
 }