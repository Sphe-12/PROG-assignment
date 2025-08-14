public class Series {
    private String  seriesID;
    private String seriesName;
    private int seriesAge;
    private int seriesEpisodes;

    public Series(String seriesID, String seriesName, int seriesAge, int seriesEpisodes) {
        this.seriesID = seriesID;
        this.seriesName = seriesName;
        this.seriesAge = seriesAge;
        this.seriesEpisodes = seriesEpisodes;
    }
    public String getSeriesID() {
        return seriesID;
    }
    public String getSeriesName() {
        return seriesName;
    }
    public int getSeriesAge() {
        return seriesAge;
    }
    public int getSeriesEpisodes() {
        return seriesEpisodes;
    }
    public void setSeriesID(String seriesID) {
        this.seriesID = seriesID;
    }
    public void setSeriesName(String seriesName) {
        this.seriesName = seriesName;
    }
    public void setSeriesAge(int seriesAge) {
        this.seriesAge = seriesAge;
    }
    public void setSeriesEpisodes(int seriesEpisodes) {
        this.seriesEpisodes = seriesEpisodes;
    }
    @Override
    public String toString() {
        return "Series ID: " + seriesID + "\nSeries Name: " + seriesName + "\nAge Restriction: " + seriesAge + "\nNumber of Episodes: " + seriesEpisodes;
    }
}