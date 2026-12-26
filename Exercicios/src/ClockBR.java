public non-sealed class ClockBR extends Clock {

    @Override
    public Clock convert(Clock clock) {
        this.second = clock.getSecond();
        this.minute = clock.getMinute();
        switch (clock) {
            case ClockUS usClock:
                this.hour = (usClock.getPeriodIndicator().equals("PM")) ? usClock.getHour() + 12 : usClock.getHour();
                break;
            case ClockBR brClock:
                this.hour = brClock.getHour();
                break;
            default:
                break;
        }
        return this;
    }
}
