package k0;

import android.drm.DrmManagerClient;
import android.os.SystemProperties;
import android.text.format.Time;

/* JADX INFO: loaded from: classes2.dex */
public class ol extends nt {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f8701b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f8702c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f8703d = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 18}, new int[]{4, 26}, new int[]{5, 12}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Runnable f8704e = new a();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Time time = new Time(Time.getCurrentTimezone());
            time.setToNow();
            byte b2 = (byte) (time.year + DrmManagerClient.ERROR_UNKNOWN);
            byte b3 = (byte) (time.month + 1);
            byte b4 = (byte) time.monthDay;
            z.k.s(227, -125, 8, (byte) time.minute, (byte) time.hour, b4, b3, b2, 0, 0, 0);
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
        otVar.f8830g = 0;
        otVar.f8838o = 0;
        u0.c.f17381m.a(l0.c0.f13064n, 1);
        st.A(this.f8704e);
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        byte b2 = bArr[i2];
        if (b2 == 16) {
            int i4 = i2 + 3;
            st.z0(12, (bArr[i4] >> 7) & 1);
            st.z0(65, (bArr[i4] >> 6) & 1);
            st.z0(16, (bArr[i4] >> 5) & 1);
            st.z0(20, (bArr[i4] >> 4) & 1);
            st.z0(19, (bArr[i4] >> 3) & 1);
            st.z0(18, (bArr[i4] >> 6) & 1);
            st.z0(13, (bArr[i4] >> 2) & 1);
            st.z0(11, (bArr[i4] >> 0) & 1);
            int i5 = i2 + 4;
            st.z0(15, (bArr[i5] >> 7) & 1);
            st.z0(14, (bArr[i5] >> 6) & 1);
            st.z0(21, (bArr[i5] >> 0) & 15);
            int i6 = i2 + 5;
            int i7 = bArr[i6] & 255;
            int i8 = i2 + 6;
            int i9 = bArr[i8] & 255;
            if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
                i7 = bArr[i8] & 255;
                i9 = bArr[i6] & 255;
            }
            if (i7 == 0) {
                st.z0(27, -2);
            } else if (i7 == 30) {
                st.z0(27, -3);
            } else if (i7 < 1 || i7 > 21) {
                st.z0(27, -1);
            } else {
                st.z0(27, i7);
            }
            if (i9 == 0) {
                st.z0(28, -2);
            }
            if (i9 == 30) {
                st.z0(28, -3);
                return;
            } else if (i9 < 1 || i9 > 21) {
                st.z0(28, -1);
                return;
            } else {
                st.z0(28, i9);
                return;
            }
        }
        if (b2 == 18) {
            byte b3 = bArr[i2 + 2];
            byte b4 = bArr[i2 + 3];
            this.f8702c = b3 & 255;
            int i10 = 0;
            while (true) {
                iArr = this.f8703d;
                if (i10 >= iArr.length) {
                    break;
                }
                int i11 = this.f8702c;
                if (i11 == iArr[i10][0]) {
                    if (i11 == 0) {
                        break;
                    }
                    this.f8701b = i10;
                    break;
                }
                i10++;
            }
            int i12 = b4 & 255;
            if (i12 == 1) {
                if (i10 < iArr.length) {
                    l0.b0.l0(iArr[i10][1], 0);
                    return;
                }
                return;
            } else {
                if (i12 == 0) {
                    int i13 = this.f8701b;
                    if (i13 < iArr.length && i13 != 255) {
                        l0.b0.l0(iArr[i13][1], 1);
                    }
                    this.f8701b = 255;
                    return;
                }
                return;
            }
        }
        if (b2 == 48) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
            return;
        }
        if (b2 != 82) {
            switch (b2) {
                case 36:
                    int i14 = bArr[i2 + 2] & 255;
                    if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                        st.z0(1, (i14 >> 7) & 1);
                        st.z0(2, (i14 >> 6) & 1);
                    } else {
                        st.z0(1, (i14 >> 6) & 1);
                        st.z0(2, (i14 >> 7) & 1);
                    }
                    st.z0(3, (i14 >> 4) & 1);
                    st.z0(4, (i14 >> 5) & 1);
                    st.z0(5, (i14 >> 3) & 1);
                    st.z0(0, (i14 >> 2) & 1);
                    break;
                case 37:
                    st.z0(98, bArr[i2 + 2] & 255);
                    st.z0(99, bArr[i2 + 3] & 255);
                    st.z0(100, bArr[i2 + 4] & 255);
                    st.z0(101, bArr[i2 + 5] & 255);
                    break;
                case 38:
                    st.m(bArr[i2 + 3], bArr[i2 + 2], 32768, false, 10740);
                    break;
            }
        }
        switch (bArr[i2 + 2] & 255) {
            case 1:
                st.z0(102, bArr[i2 + 3] & 255);
                break;
            case 2:
                st.z0(103, bArr[i2 + 3] & 255);
                break;
            case 3:
                st.z0(104, bArr[i2 + 3] & 255);
                break;
            case 4:
                st.z0(105, bArr[i2 + 3] & 255);
                break;
            case 5:
                st.z0(106, bArr[i2 + 3] & 255);
                break;
            case 6:
                st.z0(107, bArr[i2 + 3] & 255);
                break;
            case 7:
                st.z0(108, bArr[i2 + 3] & 255);
                break;
            case 8:
                st.z0(109, bArr[i2 + 3] & 255);
                break;
            case 9:
                st.z0(110, bArr[i2 + 3] & 255);
                break;
            case 10:
                st.z0(111, bArr[i2 + 3] & 255);
                break;
            case 11:
                st.z0(112, bArr[i2 + 3] & 255);
                break;
        }
    }

    @Override // k0.nt
    public void W2() {
        u0.c.f17381m.d(l0.c0.f13064n);
        l0.b0.p0(l0.c0.f13065o);
        st.r0(this.f8704e);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 113) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 == 0) {
            z.k.s(227, -126, 2, iArr[0], iArr[1]);
        } else {
            if (i2 != 1) {
                return;
            }
            z.k.s(227, -112, 1, iArr[0]);
        }
    }
}
