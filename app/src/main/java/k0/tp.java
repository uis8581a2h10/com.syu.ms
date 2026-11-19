package k0;

import android.os.SystemProperties;
import android.text.Spanned;
import android.text.format.DateFormat;
import android.text.format.Time;
import app.App;

/* JADX INFO: loaded from: classes2.dex */
public class tp extends nt {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10738b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f10739c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f10740d = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 4}, new int[]{4, 3}, new int[]{6, 0}, new int[]{7, 13}, new int[]{8, 2}, new int[]{9, 18}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Runnable f10741e = new a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f10742f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f10743g = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f10744h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Runnable f10745i = new b();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Runnable f10746j = new c();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Time time = new Time(Time.getCurrentTimezone());
            time.setToNow();
            long millis = time.toMillis(false) / 10000;
            boolean zIs24HourFormat = DateFormat.is24HourFormat(App.c());
            if (tp.this.f10742f == millis && tp.this.f10743g == zIs24HourFormat) {
                return;
            }
            tp.this.f10742f = millis;
            tp.this.f10743g = zIs24HourFormat ? 1 : 0;
            z.k.s(227, -55, 6, time.year - 2018, time.month + 1, time.weekDay, time.monthDay, time.hour, time.minute);
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.b0.b(tp.this.f10746j);
            tp.this.f10744h = 5;
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            tp tpVar = tp.this;
            int i2 = tpVar.f10744h - 1;
            tpVar.f10744h = i2;
            if (i2 <= 0) {
                l0.b0.p0(tpVar.f10746j);
                tp.this.f10744h = 5;
                return;
            }
            z.k.s(227, 129, 1, u0.b.f17301a0);
            if (u0.b.f17301a0 == 1) {
                z.k.s(227, 144, 1, 65);
                z.k.s(227, 144, 1, 66);
            }
        }
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void S2() {
        u0.c.f17381m.a(this.f10745i, 1);
        st.A(this.f10741e);
        ot otVar = this.f8513a;
        otVar.f8824a = new String[]{"com.syu.canbus"};
        otVar.f8828e = 1;
        otVar.f8829f = 1;
        otVar.f8830g = 0;
        otVar.f8832i = 1;
        otVar.f8833j = 0;
        otVar.f8838o = 0;
        otVar.f8835l = 0;
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        int i4;
        int i5;
        int i6;
        byte b2 = bArr[i2];
        if (b2 == 32) {
            byte b3 = bArr[i2 + 2];
            byte b4 = bArr[i2 + 3];
            this.f10739c = b3 & 255;
            int i7 = 0;
            while (true) {
                iArr = this.f10740d;
                if (i7 >= iArr.length) {
                    break;
                }
                int i8 = this.f10739c;
                if (i8 == iArr[i7][0]) {
                    if (i8 == 0) {
                        break;
                    }
                    this.f10738b = i7;
                    break;
                }
                i7++;
            }
            int i9 = b4 & 255;
            if (i9 == 1) {
                if (i7 < iArr.length) {
                    l0.b0.l0(iArr[i7][1], 0);
                    return;
                }
                return;
            } else {
                if (i9 == 0) {
                    int i10 = this.f10738b;
                    if (i10 < iArr.length && i10 != 255) {
                        l0.b0.l0(iArr[i10][1], 1);
                    }
                    this.f10738b = 255;
                }
                return;
            }
        }
        if (b2 == 125) {
            if ((bArr[i2 + 2] & 255) != 1) {
                return;
            }
            int i11 = i2 + 3;
            l0.c0.a((bArr[i11] >> 3) & 1, (bArr[i11] >> 4) & 1, 0);
            o1.x.C(pt.f9201f, 1049, new int[]{11, bArr[i11] & 255}, null, null);
            return;
        }
        if (b2 == 127) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
            return;
        }
        if (b2 == 40) {
            byte b5 = bArr[i2 + 2];
            if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                st.z0(2, (b5 >> 6) & 1);
                st.z0(1, (b5 >> 7) & 1);
            } else {
                st.z0(2, (b5 >> 7) & 1);
                st.z0(1, (b5 >> 6) & 1);
            }
            st.z0(4, (b5 >> 5) & 1);
            st.z0(3, (b5 >> 4) & 1);
            st.z0(5, (b5 >> 3) & 1);
            st.z0(0, (b5 >> 2) & 1);
            return;
        }
        if (b2 == 41) {
            st.i(bArr[i2 + 3] & 255, bArr[i2 + 2] & 255, false, 5570);
            return;
        }
        if (b2 == 56) {
            st.z0(144, bArr[i2 + 2] & 255);
            st.z0(145, bArr[i2 + 3] & 255);
            st.z0(146, bArr[i2 + 4] & 255);
            st.z0(147, bArr[i2 + 5] & 255);
            st.z0(140, bArr[i2 + 6] & 255);
            st.z0(141, bArr[i2 + 7] & 255);
            st.z0(142, bArr[i2 + 8] & 255);
            st.z0(143, bArr[i2 + 9] & 255);
            return;
        }
        if (b2 == 57) {
            int i12 = i2 + 6;
            st.z0(148, (bArr[i12] & 256) | (bArr[i2 + 2] & 255));
            st.z0(149, (bArr[i12] & 256) | (bArr[i2 + 3] & 255));
            st.z0(151, (bArr[i12] & 256) | (bArr[i2 + 4] & 255));
            st.z0(150, (bArr[i2 + 5] & 255) | (bArr[i12] & 256));
            return;
        }
        switch (b2) {
            case 34:
                u0.d.R2(l0.c0.E0(bArr[i2 + 2]));
                u0.d.S2(l0.c0.E0(bArr[i2 + 3]));
                u0.d.T2(l0.c0.E0(bArr[i2 + 4]));
                u0.d.U2(l0.c0.E0(bArr[i2 + 5]));
                break;
            case 35:
                int i13 = i2 + 2;
                int i14 = bArr[i13] & 255;
                int i15 = i2 + 3;
                int i16 = bArr[i15] & 255;
                int i17 = i2 + 4;
                int i18 = bArr[i17] & 255;
                int i19 = i2 + 5;
                int i20 = 255 & bArr[i19];
                if (i14 == 0 && i16 == 0 && i18 == 0 && i20 == 0) {
                    u0.d.C2(0);
                } else if ((l0.c0.f13057g != i14 || l0.c0.f13058h != i16 || l0.c0.f13059i != i18 || l0.c0.f13060j != i20) && u0.b.f17342o == 0) {
                    u0.d.C2(1);
                    l0.c0.f13061k = 4;
                    l0.b0.b(l0.c0.f13062l);
                }
                l0.c0.f13057g = i14;
                l0.c0.f13058h = i16;
                l0.c0.f13059i = i18;
                l0.c0.f13060j = i20;
                u0.d.D2(l0.c0.E0(bArr[i13]));
                u0.d.E2(l0.c0.E0(bArr[i15]));
                u0.d.F2(l0.c0.E0(bArr[i17]));
                u0.d.G2(l0.c0.E0(bArr[i19]));
                break;
            case 36:
                int i21 = bArr[i2 + 2] & 255;
                int i22 = bArr[i2 + 3] & 255;
                int i23 = bArr[i2 + 4] & 255;
                int i24 = i2 + 5;
                int i25 = bArr[i24] & 255;
                int i26 = i2 + 6;
                int i27 = bArr[i26] & 255;
                st.z0(10, (i21 >> 7) & 1);
                st.z0(11, (i21 >> 6) & 1);
                st.z0(12, (i21 >> 5) & 1);
                st.z0(63, (i21 >> 4) & 1);
                st.z0(13, (i21 >> 3) & 1);
                st.z0(16, (i21 >> 1) & 1);
                st.z0(65, (i21 >> 0) & 1);
                int i28 = i22 & 255;
                if (i28 != 1) {
                    if (i28 == 2) {
                        i4 = 0;
                        i6 = 1;
                    } else if (i28 == 3) {
                        i4 = 0;
                        i6 = 0;
                        i5 = 1;
                    } else if (i28 == 4) {
                        i6 = 0;
                        i4 = 1;
                        i5 = 1;
                    } else if (i28 != 5) {
                        i4 = 0;
                        i6 = 0;
                    } else {
                        i6 = 0;
                        i5 = 0;
                        i4 = 1;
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
                st.z0(21, i23 & 255);
                if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
                    i25 = bArr[i26] & 255;
                    i27 = bArr[i24] & 255;
                }
                if (i25 == 36) {
                    st.z0(27, -2);
                } else if (i25 == 64) {
                    st.z0(27, -3);
                } else if (i25 <= 37 || i25 >= 63) {
                    st.z0(27, -1);
                } else {
                    st.z0(27, i25 * 5);
                }
                if (i27 == 36) {
                    st.z0(28, -2);
                } else if (i27 == 64) {
                    st.z0(28, -3);
                } else if (i27 <= 37 || i27 >= 63) {
                    st.z0(28, -1);
                } else {
                    st.z0(28, i25 * 5);
                }
                int i29 = i2 + 7;
                st.z0(29, (bArr[i29] >> 4) & 15);
                st.z0(30, (bArr[i29] >> 0) & 15);
                break;
            default:
                switch (b2) {
                    case 64:
                        st.z0(152, bArr[i2 + 2] & 255);
                        st.z0(153, bArr[i2 + 3] & 255);
                        st.z0(154, bArr[i2 + 4] & 255);
                        st.z0(155, bArr[i2 + 5] & 255);
                        st.z0(156, bArr[i2 + 6] & 255);
                        st.z0(157, bArr[i2 + 7] & 255);
                        st.z0(158, bArr[i2 + 8] & 255);
                        break;
                    case 65:
                        int i30 = i2 + 2;
                        st.z0(99, (bArr[i30] >> 7) & 1);
                        st.z0(100, (bArr[i30] >> 5) & 3);
                        st.z0(101, (bArr[i30] >> 3) & 3);
                        st.z0(102, (bArr[i30] >> 2) & 1);
                        st.z0(103, (bArr[i30] >> 0) & 3);
                        int i31 = i2 + 3;
                        st.z0(104, (bArr[i31] >> 7) & 1);
                        st.z0(105, (bArr[i31] >> 3) & 7);
                        st.z0(106, (bArr[i31] >> 0) & 7);
                        int i32 = i2 + 4;
                        st.z0(107, (bArr[i32] >> 6) & 3);
                        st.z0(108, (bArr[i32] >> 4) & 3);
                        st.z0(109, (bArr[i32] >> 3) & 1);
                        st.z0(110, (bArr[i32] >> 0) & 7);
                        int i33 = i2 + 5;
                        st.z0(111, (bArr[i33] >> 7) & 1);
                        st.z0(112, (bArr[i33] >> 6) & 1);
                        st.z0(113, (bArr[i33] >> 5) & 1);
                        st.z0(114, (bArr[i33] >> 4) & 1);
                        st.z0(134, (bArr[i33] >> 3) & 1);
                        st.z0(135, (bArr[i33] >> 2) & 1);
                        st.z0(136, (bArr[i33] >> 1) & 1);
                        st.z0(137, (bArr[i33] >> 0) & 1);
                        int i34 = i2 + 6;
                        st.z0(115, (bArr[i34] >> 6) & 3);
                        st.z0(116, (bArr[i34] >> 5) & 1);
                        st.z0(117, (bArr[i34] >> 3) & 3);
                        st.z0(118, (bArr[i34] >> 2) & 1);
                        st.z0(119, (bArr[i34] >> 1) & 1);
                        st.z0(120, (bArr[i34] >> 0) & 1);
                        int i35 = i2 + 7;
                        st.z0(121, (bArr[i35] >> 6) & 3);
                        st.z0(122, (bArr[i35] >> 4) & 3);
                        st.z0(138, (bArr[i35] >> 3) & 1);
                        st.z0(139, (bArr[i35] >> 2) & 1);
                        st.z0(123, (bArr[i2 + 8] >> 0) & 255);
                        break;
                    case 66:
                        st.z0(124, bArr[i2 + 2] & 255);
                        st.z0(125, ((bArr[i2 + 4] << 8) & 65280) | (bArr[i2 + 3] & 255));
                        st.z0(126, bArr[i2 + 5] & 255);
                        st.z0(127, bArr[i2 + 6] & 255);
                        st.z0(128, ((bArr[i2 + 7] << 8) & 65280) | (bArr[i2 + 8] & 255));
                        st.z0(129, ((bArr[i2 + 9] << 8) & 65280) | (bArr[i2 + 10] & 255));
                        st.z0(130, ((bArr[i2 + 11] << 8) & 65280) | (bArr[i2 + 12] & 255));
                        st.z0(131, ((bArr[i2 + 14] << 16) & Spanned.SPAN_PRIORITY) | ((bArr[i2 + 15] << 8) & 65280) | (bArr[i2 + 16] & 255));
                        st.z0(132, ((bArr[i2 + 17] << 8) & 65280) | (bArr[i2 + 18] & 255));
                        st.z0(133, (bArr[i2 + 20] & 255) | ((bArr[i2 + 19] << 8) & 65280));
                        break;
                }
                break;
        }
    }

    @Override // k0.nt
    public void W2() {
        u0.c.f17381m.d(this.f10745i);
        l0.b0.p0(this.f10746j);
        st.r0(this.f10741e);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 159) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 == 0) {
            z.k.s(227, 168, 2, iArr[0], iArr[1]);
        } else if (i2 == 1) {
            z.k.s(227, 144, 1, iArr[0]);
        } else {
            if (i2 != 2) {
                return;
            }
            z.k.s(227, 200, 2, iArr[0], iArr[1]);
        }
    }
}
