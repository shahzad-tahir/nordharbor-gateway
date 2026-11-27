import dayjs from 'dayjs';
import { nanoid } from 'nanoid';
import { renderAlert } from './alerts.js';

const sample = { message: 'Crane <%= crane %> reports <%= level %> wind load', crane: 'STS-04', level: 'high' };
const app = document.querySelector('#app');
app.textContent = `[${dayjs().format('HH:mm')}] ${renderAlert(sample)}`;
app.dataset.alertId = nanoid(8);
