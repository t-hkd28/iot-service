import * as SensorApi from './sensor-api.js';

// HTML要素を取得する。
const form = document.querySelector('#search-form');
const limitInput = document.querySelector('#limit');
const message = document.querySelector('#message');
const count = document.querySelector('#count');
const sensorList = document.querySelector('#sensor-list');
const submitBtn = form.querySelector('button');

// APIからセンサーデータを取得し、画面に表示する。
async function loadSensors() {
    const limit = Number(limitInput.value);

    // 取得件数が1～1000の整数であることを確認する。
    if (!Number.isInteger(limit) || limit < 1 || limit > 1000) {
        // 条件を満たさない場合はエラーメッセージを表示し、処理を終了。
        showMessage("取得件数は1～1000の整数で入力してください。", true);
        return;
    }

    // データ取得中であることをメッセージに表示。
    showMessage("データを取得中です。", false);
    // 取得ボタンを一時的に無効。
    submitBtn.disabled = true;

    try {
        // SensorApi.getSensors()を呼び出してデータを取得。
        const data = await SensorApi.getSensors(limit);
		
        // 正常に取得できたことをメッセージに表示する。
        showMessage("データを取得しました。", false);

        // 取得したデータを displaySensors() に渡す。
        displaySensors(data);

    } catch (error) {
        // 取得件数を0にする。
        count.textContent = "0";
		// 表の内容を空にする。
        sensorList.replaceChildren();
        // エラー内容を画面に表示する。
        showMessage(`データを取得できませんでした。 ${error}`, true);

    } finally {
        // 取得ボタンを有効に戻す。
        submitBtn.disabled = false;
    }
}

// 取得したデータを表に表示する。
function displaySensors(sensors) {
    // 取得件数を画面に表示する。
    count.textContent = sensors.length;
    // 表の既存の行を削除する。
    sensorList.replaceChildren();
    // データが0件の場合は「データはありません。」と表示する。
    if (sensors.length === 0) {
        addCellRow(["データはありません。"], 5);
        // それ以外の場合は、各センサー情報を表の行として追加する。
    } else {
        for (let i = 0;i < sensors.length;i++) {
            addCellRow([sensors[i].sensorId,
            sensors[i].sensorType,
            sensors[i].value,
            sensors[i].unit,
            sensors[i].measuredAt]);
        }
    }
}

// 表の行を作成して追加する。
function addCellRow(values, columnCount = values.length) {
    // tr要素を作成する。
    const row = document.createElement('tr');
    // valuesそれぞれの値に対して行う（valuesは名前が違うだけでセンサーデータのこと）
    for (let i = 0;i < values.length;i++) {
        // td要素を作成し、セルに値を設定する。
        const cell = document.createElement('td');
        // セルへの値の設定には textContent を使う。
        cell.textContent = values[i];
        // valuesが1件だけの場合は、そのセルのcolSpanをcolumnCountにする。
        if (values.length === 1) {
            cell.colSpan = columnCount;
        }
        row.appendChild(cell);
    }
    // 作成した行を sensorList に追加する。
    sensorList.appendChild(row);
}

// 画面上部のメッセージを表示する。
function showMessage(text, isError) {
    // messageのtextContentにtextを設定する。
    message.textContent = text;
    // isErrorがtrueならclassNameを'error'。
    // falseなら'success'にする。
    if (isError) {
        message.className = 'error'
    } else {
        message.className = 'success'
    }
}

// フォーム送信時にページ遷移せず、データを再取得する。
form.addEventListener('submit', (event) => {
    event.preventDefault();
    loadSensors();
});

// 画面を開いたときに初回取得する。
loadSensors();
