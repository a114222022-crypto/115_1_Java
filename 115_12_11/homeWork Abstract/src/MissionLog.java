// 類別：MissionLog（任務日誌報表）
// 意義：只負責把 Mission 的紀錄「印出來」。
// 作用：印出每一步的回放，以及步數、成功、拒絕、略過、最低能源等摘要。
// 這裡只讀取資料，不執行指令，也不修改任務或探測車。
public class MissionLog {

    // printReplay：依執行順序印出每一步的指令、結果、執行後能源。
    public static void printReplay(Mission mission) {
        System.out.println("=== 任務回放 ===");
        if (mission.getStepCount() == 0) {
            System.out.println("無紀錄");
            return;
        }
        for (int i = 0; i < mission.getStepCount(); i++) {
            MissionStep step = mission.getStep(i);
            // 索引從 0 開始，顯示給人看的步驟編號從 1 開始
            System.out.println("步驟 " + (i + 1)
                    + ": 指令=" + step.getCommand()
                    + ", 結果=" + step.getResult()
                    + ", 能源=" + step.getEnergy());
        }
    }

    // printSummary：印出統計摘要。
    // scriptLength 是腳本總長度；「略過」= 腳本長度 − 實際執行的筆數。
    public static void printSummary(int scriptLength, Mission mission) {
        int steps = mission.getStepCount();
        System.out.println("步數=" + steps
                + ", 成功=" + mission.countOk()
                + ", 拒絕=" + mission.countRejected()
                + ", 略過=" + (scriptLength - steps));
        // 沒有任何紀錄時，lowestEnergy() 會回傳 -1，所以改印「無紀錄」
        if (steps == 0) {
            System.out.println("最低能源=無紀錄");
        } else {
            System.out.println("最低能源=" + mission.lowestEnergy());
        }
    }
}