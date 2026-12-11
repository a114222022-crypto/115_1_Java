// 類別：LightRover（輕型探測車）
// 意義：一種具體的探測車，探索一次得 1 份樣本（暫定值）。
public class LightRover extends Rover {
    // 建構子：能源與樣本交給父類別 Rover 保存
    public LightRover(int energy, int samples) {
        super(energy, samples);
    }

    // 覆寫探索產量
    @Override
    protected int exploreYield() {
        return 1;
    }
}