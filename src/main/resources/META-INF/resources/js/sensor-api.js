/**
 * センサー情報を取得するAPIを呼び出す。
 *
 * @param {number} limit - 取得するセンサー情報の最大件数
 * @returns {Promise<Object[]>} 取得したセンサー情報の配列
 * @throws {Error} サーバーエラーやデータ形式の不正が発生した場合
 */
export async function getSensors(limit) {
    const response = await fetch(`/api/sensors?limit=${limit}`);

    if (!response.ok) {
        const error = await response.json();
        throw new Error(`サーバーエラー（HTTP ${response.status} ${response.statusText}: ${error.message}）`);
    }

    const sensors = await response.json();
    if (!Array.isArray(sensors)) {
        throw new Error('サーバーから正しい形式のデータが返されませんでした。');
    }

    return sensors;
}
