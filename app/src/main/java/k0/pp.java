package k0;

import android.os.SystemProperties;
import android.text.format.Time;

/* JADX INFO: loaded from: classes2.dex */
public class pp extends nt {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f9098b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f9099c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f9100d = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 4}, new int[]{4, 3}, new int[]{5, 18}, new int[]{6, 12}, new int[]{7, 2}, new int[]{8, 26}, new int[]{20, 13}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Runnable f9101e = new a();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Time time = new Time(Time.getCurrentTimezone());
            time.setToNow();
            byte b2 = (byte) time.year;
            z.k.s(227, 130, 6, b2 & 255, ((b2 >> 8) & 15) | ((((byte) (time.month + 1)) << 4) & 240), (byte) time.monthDay, (byte) time.hour, (byte) time.minute, 0);
        }
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void S2() {
        u0.c.f17381m.a(l0.c0.f13064n, 1);
        st.A(this.f9101e);
        ot otVar = this.f8513a;
        otVar.f8824a = new String[]{"com.syu.canbus"};
        otVar.f8828e = 1;
        otVar.f8829f = 1;
        otVar.f8830g = 0;
        otVar.f8832i = 0;
        otVar.f8833j = 0;
        otVar.f8838o = 0;
        if (pt.f9191a == 10617286) {
            otVar.f8832i = 1;
        }
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        int i4;
        byte b2 = bArr[i2];
        if (b2 == 32) {
            byte b3 = bArr[i2 + 2];
            byte b4 = bArr[i2 + 3];
            this.f9099c = b3 & 255;
            int i5 = 0;
            while (true) {
                iArr = this.f9100d;
                if (i5 >= iArr.length) {
                    break;
                }
                int i6 = this.f9099c;
                if (i6 == iArr[i5][0]) {
                    if (i6 == 0) {
                        break;
                    }
                    this.f9098b = i5;
                    break;
                }
                i5++;
            }
            int i7 = b4 & 255;
            if (i7 == 1) {
                if (i5 < iArr.length) {
                    l0.b0.l0(iArr[i5][1], 0);
                    return;
                }
                return;
            } else {
                if (i7 == 0) {
                    int i8 = this.f9098b;
                    if (i8 < iArr.length && i8 != 255) {
                        l0.b0.l0(iArr[i8][1], 1);
                    }
                    this.f9098b = 255;
                    return;
                }
                return;
            }
        }
        if (b2 == 34) {
            u0.d.R2(l0.c0.E0(bArr[i2 + 2] & 255));
            u0.d.S2(l0.c0.E0(bArr[i2 + 3] & 255));
            u0.d.T2(l0.c0.E0(bArr[i2 + 4] & 255));
            u0.d.U2(l0.c0.E0(bArr[i2 + 5] & 255));
            return;
        }
        if (b2 == 36) {
            byte b5 = bArr[i2 + 2];
            if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                st.z0(1, (b5 >> 7) & 1);
                st.z0(2, (b5 >> 6) & 1);
            } else {
                st.z0(1, (b5 >> 6) & 1);
                st.z0(2, (b5 >> 7) & 1);
            }
            st.z0(3, (b5 >> 4) & 1);
            st.z0(4, (b5 >> 5) & 1);
            st.z0(5, (b5 >> 3) & 1);
            st.z0(0, (b5 >> 2) & 1);
            return;
        }
        if (b2 == 49) {
            st.z0(98, bArr[i2 + 2] & 255);
            st.z0(99, bArr[i2 + 3] & 255);
            st.z0(100, bArr[i2 + 4] & 255);
            st.z0(101, ((bArr[i2 + 5] << 8) & 65280) | (bArr[i2 + 6] & 255));
            st.z0(102, (bArr[i2 + 8] & 255) | ((bArr[i2 + 7] << 8) & 65280));
            return;
        }
        if (b2 == 125) {
            int i9 = bArr[i2 + 2] & 255;
            if (i9 != 1) {
                if (i9 != 3) {
                    return;
                }
                int i10 = ((bArr[i2 + 3] & 255) | ((bArr[i2 + 4] << 8) & 65280)) / 100;
                st.z0(1031, i10);
                o1.x.C(pt.f9201f, 1049, new int[]{1, i10}, null, null);
                return;
            }
            int i11 = i2 + 3;
            o1.x.C(pt.f9201f, 1049, new int[]{11, 255 & bArr[i11]}, null, null);
            if (SystemProperties.getInt("persist.fyt.leftrightlighttype", 0) == 0) {
                l0.c0.b((bArr[i11] >> 3) & 1, (bArr[i11] >> 4) & 1, 0);
                return;
            } else {
                l0.c0.a((bArr[i11] >> 3) & 1, (bArr[i11] >> 4) & 1, 0);
                return;
            }
        }
        if (b2 == 127) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
            return;
        }
        if (b2 != 40) {
            if (b2 != 41) {
                return;
            }
            st.i(bArr[i2 + 2] & 255, bArr[i2 + 3] & 255, false, 7799);
            return;
        }
        int i12 = bArr[i2 + 2] & 255;
        int i13 = bArr[i2 + 3] & 255;
        int i14 = bArr[i2 + 4] & 255;
        int i15 = bArr[i2 + 5] & 255;
        st.z0(10, (i12 >> 7) & 1);
        st.z0(11, (i12 >> 6) & 1);
        st.z0(12, (i12 >> 5) & 1);
        st.z0(65, (i12 >> 1) & 1);
        st.z0(18, (i13 >> 7) & 1);
        st.z0(19, (i13 >> 6) & 1);
        st.z0(20, (i13 >> 5) & 1);
        st.z0(21, i13 & 15);
        int i16 = -1;
        if (i14 == 0) {
            i4 = -2;
        } else if (i14 != 31) {
            i4 = (i14 < 1 || i14 > 29) ? -1 : ((i14 - 1) * 5) + 180;
        } else {
            i4 = -3;
        }
        st.z0(27, i4);
        if (i15 == 0) {
            i16 = -2;
        } else if (i15 == 31) {
            i16 = -3;
        } else if (i15 >= 1 && i15 <= 29) {
            i16 = ((i15 - 1) * 5) + 180;
        }
        st.z0(28, i16);
    }

    @Override // k0.nt
    public void W2() {
        u0.c.f17381m.d(l0.c0.f13064n);
        l0.b0.p0(l0.c0.f13065o);
        st.r0(this.f9101e);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 103) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 != 0) {
            return;
        }
        z.k.s(227, 224, 2, iArr[0], iArr[1]);
    }
}
