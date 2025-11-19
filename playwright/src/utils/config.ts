/// <reference types="node" />
 import fs from 'fs';
 import path from 'path';
 export type EnvConfig = {
 baseUrl: string;
 username?: string;
 password?: string;
 };
 const env = process.env.TEST_ENV || 'qa';
 const file = path.resolve(__dirname, '..', '..', 'environments', `${env}.json`);
 export function getConfig(): EnvConfig {
	if (!fs.existsSync(file)) {
		throw new Error(`Environment file not found: ${file}`);
	}
 return JSON.parse(fs.readFileSync(file, 'utf-8')) as EnvConfig;
 }