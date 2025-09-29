public interface ICricket {
    default String getBatsman() {
        return null;
    }

    String getStadium();

    default int getRunsScored() {
        return 0;
    }
}

