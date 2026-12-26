public non-sealed class ClockUS extends Clock {
    private String periodIndicator;

    public String getPeriodIndicator() {
        return periodIndicator;
    }

    public void setBeforeMidday() {
        this.periodIndicator = "AM";
    }

    public void setAfterMidday() {
        this.periodIndicator = "PM";
    }

    public void setHour(int hour) {
        if ((hour >= 12) && (hour <= 23)) {
            setAfterMidday();
            this.hour = hour - 12;
        } else if (hour >= 24) {
            setBeforeMidday();
            this.hour = 0;
        } else {
            this.hour = hour;
        }
    }

    @Override
    public Clock convert(Clock clock) {
        this.second = clock.getSecond();
        this.minute = clock.getMinute();
        switch (clock) {
            case ClockUS usClock:
                this.hour = usClock.getHour();
                this.periodIndicator = usClock.getPeriodIndicator();
                break;
            case ClockBR brClock:
                this.setHour(brClock.getHour());
                break;        
            default:
                break;
        }
        return this;
    }

    @Override
    public String getTime(){
        return super.getTime() + " " + this.periodIndicator;
    }
}
