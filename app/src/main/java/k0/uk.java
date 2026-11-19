package k0;

import android.os.SystemProperties;
import android.provider.CalendarContract;
import android.text.Spanned;
import android.text.format.Time;

/* JADX INFO: loaded from: classes2.dex */
public class uk extends nt {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11075b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f11076c = 255;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f11077d = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 12}, new int[]{4, 13}, new int[]{5, 18}, new int[]{6, 26}, new int[]{7, -1}, new int[]{8, 3}, new int[]{9, 4}, new int[]{12, 2}, new int[]{13, 34}, new int[]{14, 35}, new int[]{15, 29}, new int[]{16, 6}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f11078e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f11079f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Runnable f11080g = new a();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f11081h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f11082i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f11083j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Runnable f11084k = new b();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Runnable f11085l = new c();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Time time = new Time(Time.getCurrentTimezone());
            time.setToNow();
            if (uk.this.f11078e == time.hour && uk.this.f11079f == time.minute) {
                return;
            }
            z.k.s(227, 10, -53, 0, time.hour, time.minute, 0, 0, 0, 0, 0, 0, 0);
            uk.this.f11078e = time.hour;
            uk.this.f11079f = time.minute;
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.b0.b(uk.this.f11085l);
            uk ukVar = uk.this;
            ukVar.f11083j = 7;
            ukVar.f11082i = 0;
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            uk ukVar = uk.this;
            int i2 = ukVar.f11083j - 1;
            ukVar.f11083j = i2;
            if (i2 <= 0) {
                l0.b0.p0(ukVar.f11085l);
                uk.this.f11083j = 7;
            }
            if (u0.b.f17301a0 == 1) {
                switch (pt.f9195c) {
                    case 21:
                        z.k.s(227, 2, 36, 1, 48);
                        break;
                    case 22:
                        z.k.s(227, 2, 36, 2, 48);
                        break;
                    case 23:
                        z.k.s(227, 2, 36, 3, 48);
                        break;
                    case 24:
                        z.k.s(227, 2, 36, 1, 49);
                        break;
                    case 25:
                        z.k.s(227, 2, 36, 4, 48);
                        break;
                    case 26:
                        z.k.s(227, 2, 36, 1, 50);
                        break;
                }
            }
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
        otVar.f8830g = 1;
        otVar.f8829f = 1;
        otVar.f8838o = 0;
        otVar.f8832i = 0;
        int i2 = pt.f9195c;
        if (i2 == 21) {
            st.A(this.f11080g);
        } else if (i2 == 26 || i2 == 23) {
            otVar.f8824a = null;
        } else if (i2 == 24) {
            otVar.f8830g = 0;
        }
        u0.c.f17381m.a(this.f11084k, 1);
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        int i4;
        int i5;
        int i6;
        int i7;
        byte b2 = bArr[i2 + 1];
        if (b2 == -16) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
            return;
        }
        if (b2 == 17) {
            byte b3 = bArr[i2 + 4];
            byte b4 = bArr[i2 + 5];
            this.f11076c = b3 & 255;
            int i8 = 0;
            while (true) {
                iArr = this.f11077d;
                if (i8 >= iArr.length) {
                    break;
                }
                int i9 = this.f11076c;
                if (i9 == iArr[i8][0]) {
                    if (i9 == 0) {
                        break;
                    }
                    this.f11075b = i8;
                    break;
                }
                i8++;
            }
            int i10 = b4 & 255;
            if (i10 == 1) {
                if (i8 < iArr.length) {
                    l0.b0.l0(iArr[i8][1], 0);
                }
            } else if (i10 == 0) {
                int i11 = this.f11075b;
                if (i11 < iArr.length && i11 != 255) {
                    l0.b0.l0(iArr[i11][1], 1);
                }
                this.f11075b = 255;
            }
            if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                int i12 = i2 + 6;
                st.z0(2, (bArr[i12] >> 6) & 1);
                st.z0(1, (bArr[i12] >> 7) & 1);
            } else {
                int i13 = i2 + 6;
                st.z0(1, (bArr[i13] >> 6) & 1);
                st.z0(2, (bArr[i13] >> 7) & 1);
            }
            int i14 = i2 + 6;
            st.z0(3, (bArr[i14] >> 4) & 1);
            st.z0(4, (bArr[i14] >> 5) & 1);
            st.z0(5, (bArr[i14] >> 3) & 1);
            st.z0(0, (bArr[i14] >> 2) & 1);
            st.i(bArr[i2 + 9] & 255, bArr[i2 + 8] & 255, true, 540);
            return;
        }
        if (b2 != 49) {
            if (b2 == 65) {
                u0.d.R2(l0.c0.A1(bArr[i2 + 2] & 255));
                u0.d.S2(l0.c0.A1(bArr[i2 + 3] & 255));
                u0.d.T2(l0.c0.A1(bArr[i2 + 4] & 255));
                u0.d.U2(l0.c0.A1(bArr[i2 + 5] & 255));
                return;
            }
            if (b2 == 72) {
                int i15 = i2 + 2;
                st.z0(113, (bArr[i15] >> 7) & 1);
                st.z0(114, (bArr[i15] >> 6) & 1);
                st.z0(115, bArr[i2 + 4] & 255);
                st.z0(116, bArr[i2 + 5] & 255);
                st.z0(117, bArr[i2 + 6] & 255);
                st.z0(118, bArr[i2 + 7] & 255);
                st.z0(119, bArr[i2 + 9] & 255);
                st.z0(120, bArr[i2 + 10] & 255);
                st.z0(121, bArr[i2 + 11] & 255);
                st.z0(122, bArr[i2 + 12] & 255);
                return;
            }
            if (b2 == 19) {
                st.z0(99, (((bArr[i2 + 2] << 8) & 65280) | (bArr[i2 + 3] & 255)) & 65535);
                st.z0(100, (((bArr[i2 + 4] << 8) & 65280) | (bArr[i2 + 5] & 255)) & 65535);
                st.z0(101, (((bArr[i2 + 6] << 16) & Spanned.SPAN_PRIORITY) | ((bArr[i2 + 7] << 8) & 65280) | (bArr[i2 + 8] & 255)) & 16777215);
                st.z0(102, bArr[i2 + 9] & 255);
                st.z0(103, (((bArr[i2 + 10] << 8) & 65280) | (bArr[i2 + 11] & 255)) & 65535);
                st.z0(104, (((bArr[i2 + 12] << 8) & 65280) | (bArr[i2 + 13] & 255)) & 65535);
                st.z0(105, bArr[i2 + 14] & 255);
                st.z0(106, (((bArr[i2 + 15] << 8) & 65280) | (bArr[i2 + 16] & 255)) & 65535);
                st.z0(107, ((bArr[i2 + 18] & 255) | ((bArr[i2 + 17] << 8) & 65280)) & 65535);
                return;
            }
            if (b2 != 20) {
                return;
            }
            st.z0(108, bArr[i2 + 2] & 255);
            st.z0(109, bArr[i2 + 3] & 255);
            st.z0(110, bArr[i2 + 4] & 255);
            byte b5 = bArr[i2 + 5];
            st.z0(111, b5);
            if (this.f11081h != b5) {
                this.f11081h = b5;
                int i16 = this.f11082i + 1;
                this.f11082i = i16;
                st.z0(112, i16);
                return;
            }
            return;
        }
        int i17 = i2 + 2;
        st.z0(10, (bArr[i17] >> 6) & 1);
        st.z0(13, (bArr[i17] >> 3) & 1);
        int i18 = i2 + 3;
        st.z0(11, (bArr[i18] >> 6) & 1);
        st.z0(12, (bArr[i18] >> 4) & 1);
        int i19 = i2 + 4;
        st.z0(43, (bArr[i19] >> 7) & 1);
        st.z0(33, (bArr[i19] >> 6) & 1);
        st.z0(16, (bArr[i19] >> 5) & 1);
        st.z0(65, (bArr[i19] >> 4) & 1);
        int i20 = bArr[i2 + 6] & 255;
        if (i20 == 1) {
            i4 = 0;
            i5 = 0;
            i6 = 0;
            i7 = 1;
        } else if (i20 != 3) {
            if (i20 == 5) {
                i7 = 0;
                i4 = 0;
                i5 = 1;
            } else if (i20 != 6) {
                switch (i20) {
                    case 11:
                        i7 = 0;
                        i5 = 0;
                        i6 = 0;
                        i4 = 1;
                        break;
                    case 12:
                        i7 = 0;
                        i5 = 0;
                        i4 = 1;
                        i6 = 1;
                        break;
                    case 13:
                        i7 = 0;
                        i6 = 0;
                        i4 = 1;
                        i5 = 1;
                        break;
                    case 14:
                        i7 = 0;
                        i4 = 1;
                        i5 = i4;
                        break;
                    default:
                        i7 = 0;
                        i4 = 0;
                        i5 = i4;
                        break;
                }
            } else {
                i7 = 0;
                i4 = 0;
                i6 = 0;
                i5 = 1;
            }
            i6 = i5;
        } else {
            i7 = 0;
            i4 = 0;
            i5 = 0;
            i6 = 1;
        }
        st.z0(49, i7);
        st.z0(18, i4);
        st.z0(19, i5);
        st.z0(20, i6);
        st.z0(21, bArr[i2 + 7] & 255);
        int i21 = i2 + 8;
        byte b6 = bArr[i21];
        int i22 = i2 + 9;
        byte b7 = bArr[i22];
        if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
            b6 = bArr[i22];
            b7 = bArr[i21];
        }
        int i23 = b6 & 255;
        if (i23 == 254) {
            st.z0(27, -2);
        } else if (i23 == 255) {
            st.z0(27, -3);
        } else {
            st.z0(27, i23);
        }
        int i24 = b7 & 255;
        if (i24 == 254) {
            st.z0(28, -2);
        } else if (i24 == 255) {
            st.z0(28, -3);
        } else {
            st.z0(28, i24);
        }
        int i25 = bArr[i2 + 13] & 255;
        if (i25 == 0) {
            u0.d.A3(0);
        } else {
            u0.d.A3((i25 * 5) + CalendarContract.CalendarColumns.CAL_ACCESS_EDITOR);
        }
    }

    @Override // k0.nt
    public void W2() {
        u0.c.f17381m.d(this.f11084k);
        l0.b0.p0(this.f11085l);
        st.r0(this.f11080g);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 123) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 != 0) {
            return;
        }
        z.k.s(227, 3, 106, (byte) iArr[0], (byte) iArr[1], (byte) iArr[2]);
    }
}
