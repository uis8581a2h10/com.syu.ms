package k0;

import android.os.SystemProperties;
import android.provider.CalendarContract;
import android.text.format.Time;

/* JADX INFO: loaded from: classes2.dex */
public class cr extends nt {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4208b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4209c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f4210d = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 4}, new int[]{4, 3}, new int[]{6, 12}, new int[]{7, 2}, new int[]{8, 13}, new int[]{9, 18}, new int[]{10, 26}, new int[]{11, 29}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Runnable f4211e = new a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Runnable f4212f = new b();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Time time = new Time(Time.getCurrentTimezone());
            time.setToNow();
            byte b2 = (byte) time.year;
            z.k.s(227, 200, 6, b2 & 255, ((b2 >> 8) & 15) | ((((byte) (time.month + 1)) << 4) & 240), (byte) time.monthDay, (byte) time.hour, (byte) time.minute, 0);
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.c0.I();
        }
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void S2() {
        u0.c.f17381m.a(l0.c0.f13064n, 1);
        st.A(this.f4211e);
        ot otVar = this.f8513a;
        otVar.f8824a = new String[]{"com.syu.canbus"};
        otVar.f8828e = 1;
        otVar.f8829f = 1;
        otVar.f8830g = 1;
        otVar.f8832i = 1;
        otVar.f8833j = 0;
        otVar.f8838o = 0;
        st.A(this.f4212f);
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        int i4;
        int i5;
        int i6;
        int i7;
        byte b2 = bArr[i2];
        if (b2 == 32) {
            byte b3 = bArr[i2 + 2];
            byte b4 = bArr[i2 + 3];
            this.f4209c = b3 & 255;
            int i8 = 0;
            while (true) {
                iArr = this.f4210d;
                if (i8 >= iArr.length) {
                    break;
                }
                int i9 = this.f4209c;
                if (i9 == iArr[i8][0]) {
                    if (i9 == 0) {
                        break;
                    }
                    this.f4208b = i8;
                    break;
                }
                i8++;
            }
            int i10 = b4 & 255;
            if (i10 == 1) {
                if (i8 < iArr.length) {
                    l0.b0.l0(iArr[i8][1], 0);
                    return;
                }
                return;
            } else {
                if (i10 == 0) {
                    int i11 = this.f4208b;
                    if (i11 < iArr.length && i11 != 255) {
                        l0.b0.l0(iArr[i11][1], 1);
                    }
                    this.f4208b = 255;
                }
                return;
            }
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
            return;
        }
        if (b2 == 125) {
            int i12 = bArr[i2 + 2] & 255;
            if (i12 != 1) {
                if (i12 != 3) {
                    return;
                }
                int i13 = ((bArr[i2 + 3] & 255) | ((bArr[i2 + 4] << 8) & 65280)) / 100;
                st.z0(1031, i13);
                o1.x.C(pt.f9201f, 1049, new int[]{1, i13}, null, null);
                return;
            }
            int i14 = i2 + 3;
            o1.x.C(pt.f9201f, 1049, new int[]{11, 255 & bArr[i14]}, null, null);
            if (SystemProperties.getInt("persist.fyt.leftrightlighttype", 0) == 0) {
                l0.c0.b((bArr[i14] >> 3) & 1, (bArr[i14] >> 4) & 1, 0);
                return;
            } else {
                l0.c0.a((bArr[i14] >> 3) & 1, (bArr[i14] >> 4) & 1, 0);
                return;
            }
        }
        if (b2 == 127) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
            return;
        }
        switch (b2) {
            case 39:
                int i15 = i2 + 2;
                st.z0(98, (bArr[i15] >> 1) & 1);
                st.z0(99, (bArr[i15] >> 0) & 1);
                break;
            case 40:
                int i16 = bArr[i2 + 2] & 255;
                int i17 = bArr[i2 + 3] & 255;
                int i18 = bArr[i2 + 4] & 255;
                int i19 = bArr[i2 + 5] & 255;
                st.z0(10, (i16 >> 7) & 1);
                st.z0(11, (i16 >> 6) & 1);
                st.z0(12, (i16 >> 5) & 1);
                st.z0(13, (i16 >> 4) & 1);
                st.z0(53, (i16 >> 2) & 1);
                st.z0(65, (i16 >> 1) & 1);
                int i20 = (i17 >> 4) & 15;
                if (i20 != 1) {
                    if (i20 == 2) {
                        i4 = 0;
                        i6 = 1;
                    } else if (i20 == 3) {
                        i4 = 0;
                        i6 = 0;
                        i5 = 1;
                    } else if (i20 != 4) {
                        i4 = 0;
                        i6 = 0;
                    } else {
                        i6 = 0;
                        i4 = 1;
                        i5 = 1;
                    }
                    i5 = i6;
                } else {
                    i4 = 0;
                    i5 = 0;
                    i6 = 1;
                }
                st.z0(18, i4);
                st.z0(19, i6);
                st.z0(20, i5);
                st.z0(21, i17 & 15);
                if (i18 == 0) {
                    i7 = -2;
                } else if (i18 != 30) {
                    i7 = (i18 < 1 || i18 > 29) ? -1 : (i18 * 5) + 170;
                } else {
                    i7 = -3;
                }
                st.z0(27, i7);
                if (i19 == 254 || i19 == 255 || i19 == 0) {
                    u0.d.B3(0);
                } else {
                    u0.d.B3((i19 * 5) + CalendarContract.CalendarColumns.CAL_ACCESS_EDITOR);
                }
                break;
            case 41:
                st.i(bArr[i2 + 2] & 255, bArr[i2 + 3] & 255, false, 7799);
                break;
        }
    }

    @Override // k0.nt
    public void W2() {
        u0.c.f17381m.d(l0.c0.f13064n);
        l0.b0.p0(l0.c0.f13065o);
        st.r0(this.f4211e);
        st.r0(this.f4212f);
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
        if (i2 == 0) {
            z.k.s(227, 224, 2, iArr[0], iArr[1]);
        } else {
            if (i2 != 1) {
                return;
            }
            z.k.s(227, 117, 2, iArr[0], iArr[1]);
        }
    }
}
