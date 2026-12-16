package android.icu.impl;

import android.icu.text.DateFormat;
import java.util.Date;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public class CalendarAstronomer {
    public static final long DAY_MS = 86400000;
    private static final double DEG_RAD = 0.017453292519943295d;
    static final long EPOCH_2000_MS = 946598400000L;
    public static final int HOUR_MS = 3600000;
    private static final double INVALID = Double.MIN_VALUE;
    static final double JD_EPOCH = 2447891.5d;
    public static final long JULIAN_EPOCH_MS = -210866760000000L;
    public static final int MINUTE_MS = 60000;
    private static final double PI = 3.141592653589793d;
    private static final double PI2 = 6.283185307179586d;
    private static final double RAD_DEG = 57.29577951308232d;
    private static final double RAD_HOUR = 3.819718634205488d;
    public static final int SECOND_MS = 1000;
    public static final double SIDEREAL_DAY = 23.93446960027d;
    public static final double SIDEREAL_MONTH = 27.32166d;
    public static final double SIDEREAL_YEAR = 365.25636d;
    public static final double SOLAR_DAY = 24.065709816d;
    static final double SUN_E = 0.016713d;
    static final double SUN_ETA_G = 4.87650757829735d;
    static final double SUN_OMEGA_G = 4.935239984568769d;
    public static final double SYNODIC_MONTH = 29.530588853d;
    public static final double TROPICAL_YEAR = 365.242191d;
    static final double moonA = 384401.0d;
    static final double moonE = 0.0549d;
    static final double moonI = 0.08980357792017056d;
    static final double moonL0 = 5.556284436750021d;
    static final double moonN0 = 5.559050068029439d;
    static final double moonP0 = 0.6342598060246725d;
    static final double moonPi = 0.016592845198710092d;
    static final double moonT0 = 0.009042550854582622d;
    private transient double julianDay;
    private transient double meanAnomalySun;
    private transient double moonEclipLong;
    private transient Equatorial moonPosition;
    private transient double sunLongitude;
    private long time;
    public static final SolarLongitude WINTER_SOLSTICE = new SolarLongitude(4.71238898038469d);
    public static final MoonAge NEW_MOON = new MoonAge(0.0d);

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public interface AngleFunc {
        double eval();
    }

    public CalendarAstronomer() {
        this(System.currentTimeMillis());
    }

    public CalendarAstronomer(long aTime) {
        this.julianDay = INVALID;
        this.sunLongitude = INVALID;
        this.meanAnomalySun = INVALID;
        this.moonEclipLong = INVALID;
        this.moonPosition = null;
        this.time = aTime;
    }

    public void setTime(long aTime) {
        this.time = aTime;
        clearCache();
    }

    public void setJulianDay(double jdn) {
        this.time = ((long) (8.64E7d * jdn)) + JULIAN_EPOCH_MS;
        clearCache();
        this.julianDay = jdn;
    }

    public long getTime() {
        return this.time;
    }

    public Date getDate() {
        return new Date(this.time);
    }

    public double getJulianDay() {
        if (this.julianDay == INVALID) {
            this.julianDay = (this.time - JULIAN_EPOCH_MS) / 8.64E7d;
        }
        return this.julianDay;
    }

    public final Equatorial eclipticToEquatorial(double eclipLong, double eclipLat) {
        double obliq = eclipticObliquity();
        double sinE = Math.sin(obliq);
        double cosE = Math.cos(obliq);
        double sinL = Math.sin(eclipLong);
        double cosL = Math.cos(eclipLong);
        double sinB = Math.sin(eclipLat);
        double cosB = Math.cos(eclipLat);
        double tanB = Math.tan(eclipLat);
        return new Equatorial(Math.atan2((sinL * cosE) - (tanB * sinE), cosL), Math.asin((sinB * cosE) + (cosB * sinE * sinL)));
    }

    public double getSunLongitude() {
        if (this.sunLongitude == INVALID) {
            double[] result = getSunLongitude(getJulianDay());
            this.sunLongitude = result[0];
            this.meanAnomalySun = result[1];
        }
        return this.sunLongitude;
    }

    double[] getSunLongitude(double julian) {
        double day = julian - JD_EPOCH;
        double epochAngle = norm2PI(0.017202791632524146d * day);
        double meanAnomaly = norm2PI((SUN_ETA_G + epochAngle) - SUN_OMEGA_G);
        return new double[]{norm2PI(trueAnomaly(meanAnomaly, SUN_E) + SUN_OMEGA_G), meanAnomaly};
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static class SolarLongitude {
        double value;

        SolarLongitude(double val) {
            this.value = val;
        }
    }

    public long getSunTime(double desired, boolean next) {
        return timeOfAngle(new AngleFunc() { // from class: android.icu.impl.CalendarAstronomer.1
            @Override // android.icu.impl.CalendarAstronomer.AngleFunc
            public double eval() {
                return CalendarAstronomer.this.getSunLongitude();
            }
        }, desired, 365.242191d, 60000L, next);
    }

    public long getSunTime(SolarLongitude desired, boolean next) {
        return getSunTime(desired.value, next);
    }

    public Equatorial getMoonPosition() {
        if (this.moonPosition == null) {
            double sunLong = getSunLongitude();
            double day = getJulianDay() - JD_EPOCH;
            double meanLongitude = norm2PI((0.22997150421858628d * day) + moonL0);
            double meanAnomalyMoon = norm2PI((meanLongitude - (0.001944368345221015d * day)) - moonP0);
            double evection = Math.sin(((meanLongitude - sunLong) * 2.0d) - meanAnomalyMoon) * 0.022233749341155764d;
            double annual = Math.sin(this.meanAnomalySun) * 0.003242821750205464d;
            double a3 = Math.sin(this.meanAnomalySun) * 0.00645771823237902d;
            double meanAnomalyMoon2 = meanAnomalyMoon + ((evection - annual) - a3);
            double center = Math.sin(meanAnomalyMoon2) * 0.10975677534091541d;
            double a4 = Math.sin(meanAnomalyMoon2 * 2.0d) * 0.0037350045992678655d;
            double moonLongitude = (((meanLongitude + evection) + center) - annual) + a4;
            double variation = Math.sin((moonLongitude - sunLong) * 2.0d) * 0.011489502465878671d;
            double moonLongitude2 = moonLongitude + variation;
            double nodeLongitude = norm2PI(moonN0 - (9.242199067718253E-4d * day)) - (Math.sin(this.meanAnomalySun) * 0.0027925268031909274d);
            double y = Math.sin(moonLongitude2 - nodeLongitude);
            double x = Math.cos(moonLongitude2 - nodeLongitude);
            this.moonEclipLong = Math.atan2(y * Math.cos(moonI), x) + nodeLongitude;
            double moonEclipLat = Math.asin(Math.sin(moonI) * y);
            this.moonPosition = eclipticToEquatorial(this.moonEclipLong, moonEclipLat);
        }
        return this.moonPosition;
    }

    public double getMoonAge() {
        getMoonPosition();
        return norm2PI(this.moonEclipLong - this.sunLongitude);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static class MoonAge {
        double value;

        MoonAge(double val) {
            this.value = val;
        }
    }

    public long getMoonTime(double desired, boolean next) {
        return timeOfAngle(new AngleFunc() { // from class: android.icu.impl.CalendarAstronomer.2
            @Override // android.icu.impl.CalendarAstronomer.AngleFunc
            public double eval() {
                return CalendarAstronomer.this.getMoonAge();
            }
        }, desired, 29.530588853d, 60000L, next);
    }

    public long getMoonTime(MoonAge desired, boolean next) {
        return getMoonTime(desired.value, next);
    }

    private long timeOfAngle(AngleFunc func, double desired, double periodDays, long epsilon, boolean next) {
        double lastAngle = func.eval();
        double deltaAngle = norm2PI(desired - lastAngle);
        double deltaT = (((next ? 0.0d : -6.283185307179586d) + deltaAngle) * (periodDays * 8.64E7d)) / PI2;
        double lastDeltaT = deltaT;
        long startTime = this.time;
        setTime(this.time + ((long) deltaT));
        while (true) {
            double angle = func.eval();
            double factor = Math.abs(deltaT / normPI(angle - lastAngle));
            deltaT = normPI(desired - angle) * factor;
            if (Math.abs(deltaT) <= Math.abs(lastDeltaT)) {
                double deltaAngle2 = deltaAngle;
                lastDeltaT = deltaT;
                setTime(this.time + ((long) deltaT));
                if (Math.abs(deltaT) > epsilon) {
                    deltaAngle = deltaAngle2;
                    lastAngle = angle;
                } else {
                    return this.time;
                }
            } else {
                long delta = (long) ((8.64E7d * periodDays) / 8.0d);
                setTime((next ? delta : -delta) + startTime);
                return timeOfAngle(func, desired, periodDays, epsilon, next);
            }
        }
    }

    private static final double normalize(double value, double range) {
        return value - (Math.floor(value / range) * range);
    }

    private static final double norm2PI(double angle) {
        return normalize(angle, PI2);
    }

    private static final double normPI(double angle) {
        return normalize(angle + PI, PI2) - PI;
    }

    private double trueAnomaly(double meanAnomaly, double eccentricity) {
        double delta;
        double E = meanAnomaly;
        do {
            delta = (E - (Math.sin(E) * eccentricity)) - meanAnomaly;
            E -= delta / (1.0d - (Math.cos(E) * eccentricity));
        } while (Math.abs(delta) > 1.0E-5d);
        return Math.atan(Math.tan(E / 2.0d) * Math.sqrt((eccentricity + 1.0d) / (1.0d - eccentricity))) * 2.0d;
    }

    private double eclipticObliquity() {
        double T = (getJulianDay() - 2451545.0d) / 36525.0d;
        double eclipObliquity = ((23.439292d - (0.013004166666666666d * T)) - ((1.6666666666666665E-7d * T) * T)) + (5.027777777777778E-7d * T * T * T);
        return DEG_RAD * eclipObliquity;
    }

    private void clearCache() {
        this.julianDay = INVALID;
        this.sunLongitude = INVALID;
        this.meanAnomalySun = INVALID;
        this.moonEclipLong = INVALID;
        this.moonPosition = null;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static final class Ecliptic {
        public final double latitude;
        public final double longitude;

        public Ecliptic(double lat, double lon) {
            this.latitude = lat;
            this.longitude = lon;
        }

        public String toString() {
            return Double.toString(this.longitude * CalendarAstronomer.RAD_DEG) + "," + (this.latitude * CalendarAstronomer.RAD_DEG);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static final class Equatorial {
        public final double ascension;
        public final double declination;

        public Equatorial(double asc, double dec) {
            this.ascension = asc;
            this.declination = dec;
        }

        public String toString() {
            return Double.toString(this.ascension * CalendarAstronomer.RAD_DEG) + "," + (this.declination * CalendarAstronomer.RAD_DEG);
        }

        public String toHmsString() {
            return CalendarAstronomer.radToHms(this.ascension) + "," + CalendarAstronomer.radToDms(this.declination);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String radToHms(double angle) {
        int hrs = (int) (angle * RAD_HOUR);
        int min = (int) (((angle * RAD_HOUR) - hrs) * 60.0d);
        int sec = (int) ((((RAD_HOUR * angle) - hrs) - (min / 60.0d)) * 3600.0d);
        return Integer.toString(hrs) + "h" + min + DateFormat.MINUTE + sec + DateFormat.SECOND;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String radToDms(double angle) {
        int deg = (int) (angle * RAD_DEG);
        int min = (int) (((angle * RAD_DEG) - deg) * 60.0d);
        int sec = (int) ((((RAD_DEG * angle) - deg) - (min / 60.0d)) * 3600.0d);
        return Integer.toString(deg) + "°" + min + "'" + sec + "\"";
    }
}
