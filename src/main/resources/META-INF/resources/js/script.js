import * as SensorApi from './sensor-api.js';

const form = document.querySelector('#search-form');
const limitInput = document.querySelector('#limit');
const message = document.querySelector('#message');
const count = document.querySelector('#count');
const sensorList = document.querySelector('#sensor-list');

// APIからセンサーデータを取得する。
async function loadSensors() {
    const limit = Number(limitInput.value);

    // 件数は1～1000の整数に限定する。
    if (!Number.isInteger(limit) || limit < 1 || limit > 1000) {
        showMessage('取得件数は1～1000の整数で入力してください。', true);
        return;
    }

    message.textContent = 'データを取得しています。';
    message.className = '';
    form.querySelector('button').disabled = true;

    try {
        const sensors = await SensorApi.getSensors(limit);
        displaySensors(sensors);
        showMessage('データを取得しました。', false);
    } catch (error) {
        count.textContent = '0';
        sensorList.replaceChildren();
        showMessage(`データを取得できませんでした。${error.message}`, true);
    } finally {
        form.querySelector('button').disabled = false;
    }
}

// 取得したデータを表に表示する。
function displaySensors(sensors) {
    count.textContent = sensors.length;
    sensorList.replaceChildren();

    if (sensors.length === 0) {
        addCellRow(['データはありません。'], 5);
        return;
    }

    sensors.forEach((sensor) => {
        addCellRow([
            sensor.sensorId,
            sensor.sensorType,
            sensor.value,
            sensor.unit,
            sensor.measuredAt
        ]);
    });
}

// 表の行を作成する。textContentを使い、安全に文字列を表示する。
function addCellRow(values, columnCount = values.length) {
    const row = document.createElement('tr');

    values.forEach((value) => {
        const cell = document.createElement('td');
        cell.textContent = value ?? '';
        row.appendChild(cell);
    });

    if (values.length === 1) {
        row.firstElementChild.colSpan = columnCount;
    }
    sensorList.appendChild(row);
}

function showMessage(text, isError) {
    message.textContent = text;
    message.className = isError ? 'error' : 'success';
}

form.addEventListener('submit', (event) => {
    event.preventDefault();
    loadSensors();
});

// 画面を開いたときに初回取得する。
loadSensors();
