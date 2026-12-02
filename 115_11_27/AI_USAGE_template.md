# 第八週AI使用與驗證紀錄

學生姓名／學號：[陳奕璇/A114222022]。一次主要活動填一列即可；沒有真實AI也能用課堂模擬完成。不要上傳帳密、個資或未授權內容。

| 使用目的與來源 | Prompt／建議摘要 | 採納或拒絕及理由 | 人工驗證方式與結果 | 最終修改 |
|---|---|---|---|---|
| 程式實作與除錯（真實工具：Gemini，2026-12-02） | 協助完成 `Rover` 與 `HeavyRover` 的繼承與方法覆寫（TODO 1、2、4），並排解測試執行與存檔編譯問題。 | **採納建議**：在 `Rover.explore()` 改呼叫 `exploreYield()`，並於 `HeavyRover` 使用 `@Override` 覆寫 `protected int exploreYield()`（回傳 3）與 `public String execute(int command)`（指令 4 交由 `drill()`，其餘呼叫 `super.execute()`）。<br>**本人調整**：修正原本誤改到 `starter/` 目錄與未重新存檔編譯的問題。 | 1. **修正前測試**：未重新存檔編譯 `src/` 時執行 `HeavyRoverTry`，終端機印出 `探索後: 6/5/2/1（預期 6/6/2/1）不符`（產量仍為舊版 2 份）。<br>2. **修正後驗證**：確認 `src/Rover.java` 與 `src/HeavyRover.java` 存檔並以 `javac` 重新編譯後，執行 `HeavyRoverTry` 與 `DrillMissionTry`，所有測試項目皆顯示「相符」。 | 保留 `src/Rover.java` 的 `addSamples(exploreYield())` 與 `src/HeavyRover.java` 兩個 `@Override` 方法，移除測試過程複製的額外檔案並確認全部存檔。 |

## 虛構填寫示範（非學生本人紀錄，非真實AI對話）

| 使用目的與來源 | Prompt／建議摘要 | 採納或拒絕及理由 | 人工驗證方式與結果 | 最終修改 |
|---|---|---|---|---|
| 課堂Code Review，教師設計的模擬AI | 讓重型車探索得3份；建議在子類別新增同名private explore | 拒絕此做法；父類別private方法不被覆寫，execute仍走父類別流程 | 先預測可編譯但不改產量；HeavyRoverTry的「探索後」與「完成後狀態維持」顯示「不符」；加@Override編譯失敗；修正後同入口十五行都顯示「相符」 | 移除無效private方法，改覆寫protected int exploreYield()，保留drill與execute |

本人E1預測：若只在子類別新增同名 `private explore()`，因為 `private` 方法不具多型覆寫效果，`Rover.execute(1)` 仍會呼叫父類別原本的 `explore()`，導致雖然可編譯但探索產量維持 2 份，無法達成重型車得 3 份的規格。
修正前commit／證據：[請填入你的 git commit 編號，或填寫「終端機執行 HeavyRoverTry 截圖：探索後顯示 6/5/2/1（預期 6/6/2/1）不符」]。
修正後commit／相同案例重測：[請填入修正後的 git commit 編號，或填寫「重新存檔並執行 javac 編譯後重測 HeavyRoverTry，探索後變為 6/6/2/1（預期 6/6/2/1）相符，全部案例通過」]。
三至五句補強Prompt：請依據 Java 繼承與多型規則實作，不要在子類別宣告同名的 `private` 方法。請檢查父類別 `Rover` 中 `exploreYield()` 的存取權限，在子類別 `HeavyRover` 中加上 `@Override` 正確覆寫該方法回傳 3。同時在覆寫 `execute(int command)` 時，僅攔截指令 4 呼叫 `drill()`，其餘指令務必透過 `super.execute(command)` 交回父類別處理，避免重複撰寫狀態檢查或 `switch` 邏輯。

若另用真實AI，新增一列，記工具及日期，分開說明哪些建議採納、哪些由本人修改。AI宣稱通過不算人工驗證。

![](https://picgocloud.com/m/bpzj13ef/57851bec-78b1-4f3c-99f5-99acb1f3d904.png)
![](https://picgocloud.com/m/bpzj13ef/bc050eed-bcfa-4afd-b7ae-8e69b7c7d31a.png)
![](https://picgocloud.com/m/bpzj13ef/b94e4648-81e6-4d5e-a65f-40615cc8b6d8.png)