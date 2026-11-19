package k0;

import android.drm.DrmManagerClient;
import android.os.SystemProperties;
import android.provider.CalendarContract;
import android.text.format.DateFormat;
import android.text.format.Time;
import app.App;

/* JADX INFO: loaded from: classes2.dex */
public class xl extends nt {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f12241b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f12242c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f12243d = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 4}, new int[]{4, 3}, new int[]{5, 18}, new int[]{6, 12}, new int[]{7, 2}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Runnable f12244e = new a();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Time time = new Time(Time.getCurrentTimezone());
            time.setToNow();
            z.k.s(227, -58, 6, (byte) (time.year + DrmManagerClient.ERROR_UNKNOWN), (byte) (time.month + 1), (byte) time.monthDay, (byte) time.hour, (byte) time.minute, !DateFormat.is24HourFormat(App.c()) ? 1 : 0);
        }
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void S2() {
        ot otVar = this.f8513a;
        otVar.f8824a = new String[]{"com.syu.canbus"};
        otVar.f8828e = 1;
        otVar.f8829f = 1;
        otVar.f8830g = 1;
        otVar.f8825b = 0;
        otVar.f8826c = 0;
        otVar.f8838o = 0;
        otVar.f8832i = 0;
        u0.c.f17381m.a(l0.c0.f13064n, 1);
        st.A(this.f12244e);
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        byte b2 = bArr[i2];
        if (b2 == 32) {
            byte b3 = bArr[i2 + 2];
            byte b4 = bArr[i2 + 3];
            this.f12242c = b3 & 255;
            int i4 = 0;
            while (true) {
                iArr = this.f12243d;
                if (i4 >= iArr.length) {
                    break;
                }
                int i5 = this.f12242c;
                if (i5 == iArr[i4][0]) {
                    if (i5 == 0) {
                        break;
                    }
                    this.f12241b = i4;
                    break;
                }
                i4++;
            }
            int i6 = b4 & 255;
            if (i6 == 1) {
                if (i4 < iArr.length) {
                    l0.b0.l0(iArr[i4][1], 0);
                    return;
                }
                return;
            } else {
                if (i6 == 0) {
                    int i7 = this.f12241b;
                    if (i7 < iArr.length && i7 != 255) {
                        l0.b0.l0(iArr[i7][1], 1);
                    }
                    this.f12241b = 255;
                    return;
                }
                return;
            }
        }
        if (b2 != 33) {
            if (b2 == 36) {
                int i8 = bArr[i2 + 3] & 255;
                if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                    st.z0(1, (i8 >> 1) & 1);
                    st.z0(2, (i8 >> 0) & 1);
                } else {
                    st.z0(1, (i8 >> 0) & 1);
                    st.z0(2, (i8 >> 1) & 1);
                }
                st.z0(4, (i8 >> 3) & 1);
                st.z0(3, (i8 >> 2) & 1);
                return;
            }
            if (b2 == 38) {
                st.i(bArr[i2 + 2], bArr[i2 + 3], false, 540);
                return;
            }
            if (b2 == 48) {
                st.M(new String(bArr, i2 + 2, i3 - 2));
                return;
            } else {
                if (b2 != 56) {
                    return;
                }
                int i9 = i2 + 2;
                st.z0(98, (bArr[i9] >> 0) & 1);
                st.z0(99, (bArr[i9] >> 1) & 1);
                return;
            }
        }
        int i10 = bArr[i2 + 2] & 255;
        int i11 = bArr[i2 + 3] & 255;
        int i12 = bArr[i2 + 4] & 255;
        int i13 = bArr[i2 + 5] & 255;
        int i14 = bArr[i2 + 6] & 255;
        st.z0(10, (i10 >> 7) & 1);
        st.z0(11, (i10 >> 6) & 1);
        st.z0(12, (i10 >> 5) & 1);
        st.z0(13, (i10 >> 4) & 1);
        st.z0(16, (i10 >> 3) & 1);
        st.z0(65, (i10 >> 1) & 1);
        st.z0(18, (i11 >> 7) & 1);
        st.z0(19, (i11 >> 6) & 1);
        st.z0(20, (i11 >> 5) & 1);
        st.z0(21, i11 & 15);
        st.z0(27, i12 & 255);
        if (i14 == 240) {
            u0.d.A3((i13 * 10) + CalendarContract.CalendarColumns.CAL_ACCESS_EDITOR);
        } else if (i14 == 15) {
            u0.d.B3((268435456 | ((i13 * 10) + CalendarContract.CalendarColumns.CAL_ACCESS_EDITOR)) & (-1));
        } else {
            u0.d.B3(0);
        }
    }

    @Override // k0.nt
    public void W2() {
        u0.c.f17381m.d(l0.c0.f13064n);
        l0.b0.p0(l0.c0.f13065o);
        st.r0(this.f12244e);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 100) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 != 0) {
            return;
        }
        z.k.s(227, 198, 2, iArr[0], iArr[1]);
    }
}
