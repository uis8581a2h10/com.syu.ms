package android.graphics;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.FloatMath;

/* JADX INFO: loaded from: classes.dex */
public class PointF implements Parcelable {
    public static final Parcelable.Creator<PointF> CREATOR = new Parcelable.Creator<PointF>() { // from class: android.graphics.PointF.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PointF createFromParcel(Parcel parcel) {
            PointF pointF = new PointF();
            pointF.readFromParcel(parcel);
            return pointF;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PointF[] newArray(int i2) {
            return new PointF[i2];
        }
    };

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public float f144x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public float f145y;

    public PointF() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final boolean equals(float f2, float f3) {
        return this.f144x == f2 && this.f145y == f3;
    }

    public int hashCode() {
        float f2 = this.f144x;
        int iFloatToIntBits = (f2 != 0.0f ? Float.floatToIntBits(f2) : 0) * 31;
        float f3 = this.f145y;
        return iFloatToIntBits + (f3 != 0.0f ? Float.floatToIntBits(f3) : 0);
    }

    public final float length() {
        return length(this.f144x, this.f145y);
    }

    public final void negate() {
        this.f144x = -this.f144x;
        this.f145y = -this.f145y;
    }

    public final void offset(float f2, float f3) {
        this.f144x += f2;
        this.f145y += f3;
    }

    public void readFromParcel(Parcel parcel) {
        this.f144x = parcel.readFloat();
        this.f145y = parcel.readFloat();
    }

    public final void set(float f2, float f3) {
        this.f144x = f2;
        this.f145y = f3;
    }

    public String toString() {
        return "PointF(" + this.f144x + ", " + this.f145y + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeFloat(this.f144x);
        parcel.writeFloat(this.f145y);
    }

    public PointF(float f2, float f3) {
        this.f144x = f2;
        this.f145y = f3;
    }

    public static float length(float f2, float f3) {
        return FloatMath.sqrt((f2 * f2) + (f3 * f3));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        PointF pointF = (PointF) obj;
        return Float.compare(pointF.f144x, this.f144x) == 0 && Float.compare(pointF.f145y, this.f145y) == 0;
    }

    public final void set(PointF pointF) {
        this.f144x = pointF.f144x;
        this.f145y = pointF.f145y;
    }

    public PointF(Point point) {
        this.f144x = point.f142x;
        this.f145y = point.f143y;
    }
}
