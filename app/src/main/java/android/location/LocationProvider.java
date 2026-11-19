package android.location;

import com.android.internal.location.ProviderProperties;

/* JADX INFO: loaded from: classes.dex */
public class LocationProvider {
    public static final int AVAILABLE = 2;
    public static final String BAD_CHARS_REGEX = "[^a-zA-Z0-9]";
    public static final int OUT_OF_SERVICE = 0;
    public static final int TEMPORARILY_UNAVAILABLE = 1;
    private final String mName;
    private final ProviderProperties mProperties;

    public LocationProvider(String str, ProviderProperties providerProperties) {
        if (!str.matches(BAD_CHARS_REGEX)) {
            this.mName = str;
            this.mProperties = providerProperties;
        } else {
            throw new IllegalArgumentException("provider name contains illegal character: " + str);
        }
    }

    public static boolean propertiesMeetCriteria(String str, ProviderProperties providerProperties, Criteria criteria) {
        if (LocationManager.PASSIVE_PROVIDER.equals(str) || providerProperties == null) {
            return false;
        }
        if (criteria.getAccuracy() != 0 && criteria.getAccuracy() < providerProperties.f1011i) {
            return false;
        }
        if (criteria.getPowerRequirement() != 0 && criteria.getPowerRequirement() < providerProperties.f1010h) {
            return false;
        }
        if (criteria.isAltitudeRequired() && !providerProperties.f1007e) {
            return false;
        }
        if (criteria.isSpeedRequired() && !providerProperties.f1008f) {
            return false;
        }
        if (!criteria.isBearingRequired() || providerProperties.f1009g) {
            return criteria.isCostAllowed() || !providerProperties.f1006d;
        }
        return false;
    }

    public int getAccuracy() {
        return this.mProperties.f1011i;
    }

    public String getName() {
        return this.mName;
    }

    public int getPowerRequirement() {
        return this.mProperties.f1010h;
    }

    public boolean hasMonetaryCost() {
        return this.mProperties.f1006d;
    }

    public boolean meetsCriteria(Criteria criteria) {
        return propertiesMeetCriteria(this.mName, this.mProperties, criteria);
    }

    public boolean requiresCell() {
        return this.mProperties.f1005c;
    }

    public boolean requiresNetwork() {
        return this.mProperties.f1003a;
    }

    public boolean requiresSatellite() {
        return this.mProperties.f1004b;
    }

    public boolean supportsAltitude() {
        return this.mProperties.f1007e;
    }

    public boolean supportsBearing() {
        return this.mProperties.f1009g;
    }

    public boolean supportsSpeed() {
        return this.mProperties.f1008f;
    }
}
