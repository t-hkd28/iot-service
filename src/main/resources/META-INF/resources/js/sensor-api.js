/**
 * センサー情報を取得するAPIを呼び出す。
 *
 * @param {number} limit - 取得するセンサー情報の最大件数
 * @returns {Promise<Object[]>} 取得したセンサー情報の配列
 * @throws {Error} サーバーエラーやデータ形式の不正が発生した場合
 */
export async function getSensors(limit) {
    const response = await fetch(`/api/sensors?limit=${encodeURIComponent(limit)}`);

    if (!response.ok()) {
        const error = await response.json();
        throw new Error(`データを取得できませんでした。:  ${response.status} ${response.statusText} ${error.message}`);
    }

    const data = await response.json();

    if (!Array.isArray(data)) {
        throw new Error('取得したデータの形式が不正です（配列ではありません）。');
    }

    return data;
}
