package com.android.internal.widget;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
class LockPatternView$SavedState extends View.BaseSavedState {
    public static final Parcelable.Creator<LockPatternView$SavedState> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f1511a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1512b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f1513c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f1514d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f1515e;

    public static class a implements Parcelable.Creator<LockPatternView$SavedState> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public LockPatternView$SavedState createFromParcel(Parcel parcel) {
            return new LockPatternView$SavedState(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public LockPatternView$SavedState[] newArray(int i2) {
            return new LockPatternView$SavedState[i2];
        }
    }

    @Override // android.view.AbsSavedState, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        super.writeToParcel(parcel, i2);
        parcel.writeString(this.f1511a);
        parcel.writeInt(this.f1512b);
        parcel.writeValue(Boolean.valueOf(this.f1513c));
        parcel.writeValue(Boolean.valueOf(this.f1514d));
        parcel.writeValue(Boolean.valueOf(this.f1515e));
    }

    public LockPatternView$SavedState(Parcel parcel) {
        super(parcel);
        this.f1511a = parcel.readString();
        this.f1512b = parcel.readInt();
        this.f1513c = ((Boolean) parcel.readValue(null)).booleanValue();
        this.f1514d = ((Boolean) parcel.readValue(null)).booleanValue();
        this.f1515e = ((Boolean) parcel.readValue(null)).booleanValue();
    }
}
