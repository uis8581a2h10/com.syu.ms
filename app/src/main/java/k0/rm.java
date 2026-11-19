package k0;

import android.os.SystemProperties;
import android.text.Spanned;
import android.text.format.DateFormat;
import android.text.format.Time;
import app.App;

/* JADX INFO: loaded from: classes2.dex */
public class rm extends nt {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f9906b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f9907c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f9908d = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 4}, new int[]{4, 3}, new int[]{6, 12}, new int[]{7, 2}, new int[]{8, 54}, new int[]{21, 5}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f9909e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f9910f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f9911g = 255;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Runnable f9912h = new a();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Time time = new Time(Time.getCurrentTimezone());
            time.setToNow();
            z.k.s(227, 201, 3, time.minute, time.hour, DateFormat.is24HourFormat(App.c()) ? 1 : 0);
            int i2 = pt.f9191a;
            if (i2 == 8389061) {
                z.k.s(227, 238, 2, 1, 1);
            } else {
                if (i2 != 10617287) {
                    return;
                }
                z.k.s(227, 238, 2, 1, 2);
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
        otVar.f8829f = 1;
        otVar.f8835l = 0;
        otVar.f8830g = 0;
        otVar.f8838o = 0;
        switch (pt.f9191a) {
            case 1769925:
            case 8454596:
            case 9241028:
                otVar.f8832i = 0;
                break;
            case 1835461:
            case 8389061:
            case 10617287:
            case 14483910:
                otVar.f8832i = 1;
                break;
        }
        u0.c.f17381m.a(l0.c0.f13064n, 1);
        st.A(this.f9912h);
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
            int i7 = b3 & 255;
            this.f9907c = i7;
            int i8 = 0;
            while (true) {
                iArr = this.f9908d;
                if (i8 >= iArr.length) {
                    break;
                }
                int i9 = this.f9907c;
                if (i9 == iArr[i8][0]) {
                    if (i9 == 0) {
                        break;
                    }
                    this.f9906b = i8;
                    this.f9911g = i9;
                    break;
                }
                i8++;
            }
            if (i7 == 0) {
                if (this.f9911g != 7) {
                    if ((b4 & 255) == 0) {
                        int i10 = this.f9906b;
                        if (i10 < iArr.length && i10 != 255) {
                            l0.b0.l0(iArr[i10][1], 1);
                        }
                        this.f9906b = 255;
                    }
                } else if (!this.f9910f) {
                    l0.b0.l0(13, 0);
                    l0.b0.l0(13, 1);
                }
                this.f9910f = false;
                this.f9909e = 0;
                this.f9911g = 0;
            }
            if (i7 != 7) {
                int i11 = b4 & 255;
                if (i11 == 1) {
                    if (i8 < iArr.length) {
                        l0.b0.l0(iArr[i8][1], 0);
                        return;
                    }
                    return;
                } else {
                    if (i11 == 0) {
                        int i12 = this.f9906b;
                        if (i12 < iArr.length && i12 != 255) {
                            l0.b0.l0(iArr[i12][1], 1);
                        }
                        this.f9906b = 255;
                        return;
                    }
                    return;
                }
            }
            if (this.f9909e != b4) {
                this.f9909e = b4;
                if (b4 == 1) {
                    this.f9910f = false;
                    return;
                }
                if (b4 == 2) {
                    this.f9910f = true;
                    switch (pt.f9191a) {
                        case 8389061:
                        case 10617287:
                            l0.b0.l0(18, 0);
                            l0.b0.l0(18, 1);
                            break;
                        case 8454596:
                        case 9241028:
                            l0.b0.l0(2, 0);
                            l0.b0.l0(2, 1);
                            break;
                        default:
                            l0.b0.l0(18, 0);
                            l0.b0.l0(18, 1);
                            break;
                    }
                }
                return;
            }
            return;
        }
        if (b2 == 125) {
            if ((bArr[i2 + 2] & 255) != 1) {
                return;
            }
            int i13 = i2 + 3;
            l0.c0.a((bArr[i13] >> 3) & 1, (bArr[i13] >> 4) & 1, 0);
            o1.x.C(pt.f9201f, 1049, new int[]{11, bArr[i13] & 255}, null, null);
            return;
        }
        if (b2 == 127) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
            return;
        }
        if (b2 == 40) {
            int i14 = bArr[i2 + 2] & 255;
            if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                st.z0(1, (i14 >> 7) & 1);
                st.z0(2, (i14 >> 6) & 1);
            } else {
                st.z0(2, (i14 >> 7) & 1);
                st.z0(1, (i14 >> 6) & 1);
            }
            st.z0(4, (i14 >> 5) & 1);
            st.z0(3, (i14 >> 4) & 1);
            st.z0(5, (i14 >> 3) & 1);
            return;
        }
        if (b2 == 41) {
            st.i(bArr[i2 + 3], bArr[i2 + 2], false, 5420);
            return;
        }
        if (b2 == 56) {
            byte b5 = bArr[i2 + 2];
            byte b6 = bArr[i2 + 3];
            byte b7 = bArr[i2 + 4];
            byte b8 = bArr[i2 + 5];
            byte b9 = bArr[i2 + 6];
            byte b10 = bArr[i2 + 7];
            byte b11 = bArr[i2 + 8];
            byte b12 = bArr[i2 + 9];
            st.z0(102, b5 & 255);
            st.z0(103, b6 & 255);
            st.z0(104, b7 & 255);
            st.z0(105, b8 & 255);
            st.z0(98, b9 & 255);
            st.z0(99, b10 & 255);
            st.z0(100, b11 & 255);
            st.z0(101, b12 & 255);
            return;
        }
        if (b2 == 57) {
            int i15 = i2 + 2;
            st.z0(113, (bArr[i15] >> 0) & 15);
            st.z0(114, (bArr[i15] >> 4) & 15);
            int i16 = i2 + 3;
            st.z0(115, (bArr[i16] >> 0) & 15);
            st.z0(116, (bArr[i16] >> 4) & 15);
            return;
        }
        if (b2 == 65) {
            st.z0(106, bArr[i2 + 2] & 255);
            st.z0(107, bArr[i2 + 3] & 255);
            st.z0(108, bArr[i2 + 4] & 255);
            st.z0(109, bArr[i2 + 5] & 255);
            st.z0(110, bArr[i2 + 6] & 255);
            st.z0(111, bArr[i2 + 7] & 255);
            st.z0(112, bArr[i2 + 8] & 255);
            st.z0(117, bArr[i2 + 9] & 255);
            st.z0(118, bArr[i2 + 10] & 255);
            st.z0(119, bArr[i2 + 11] & 255);
            st.z0(120, bArr[i2 + 12] & 255);
            st.z0(121, bArr[i2 + 13] & 255);
            int i17 = i2 + 14;
            st.z0(131, (bArr[i17] >> 7) & 1);
            st.z0(132, (bArr[i17] >> 6) & 1);
            st.z0(133, (bArr[i17] >> 5) & 1);
            st.z0(134, (bArr[i17] >> 4) & 1);
            st.z0(135, (bArr[i17] >> 0) & 15);
            st.z0(136, bArr[i2 + 15] & 255);
            return;
        }
        if (b2 == 66) {
            st.z0(122, bArr[i2 + 2] & 255);
            st.z0(123, ((bArr[i2 + 4] << 8) & 65280) | (bArr[i2 + 3] & 255));
            st.z0(124, bArr[i2 + 5] & 255);
            st.z0(125, ((bArr[i2 + 8] << 16) & Spanned.SPAN_PRIORITY) | ((bArr[i2 + 7] << 8) & 65280) | (bArr[i2 + 6] & 255));
            st.z0(126, ((bArr[i2 + 10] << 8) & 65280) | (bArr[i2 + 9] & 255));
            st.z0(127, bArr[i2 + 11] & 255);
            st.z0(128, bArr[i2 + 12] & 255);
            st.z0(129, bArr[i2 + 13] & 255);
            st.z0(130, (bArr[i2 + 14] + 1) & 255);
            return;
        }
        switch (b2) {
            case 34:
                u0.d.R2(l0.c0.M0(bArr[i2 + 2] & 255));
                u0.d.S2(l0.c0.M0(bArr[i2 + 3] & 255));
                u0.d.T2(l0.c0.M0(bArr[i2 + 4] & 255));
                u0.d.U2(l0.c0.M0(bArr[i2 + 5] & 255));
                break;
            case 35:
                int i18 = i2 + 2;
                int i19 = bArr[i18] & 255;
                int i20 = i2 + 3;
                int i21 = bArr[i20] & 255;
                int i22 = i2 + 4;
                int i23 = bArr[i22] & 255;
                int i24 = i2 + 5;
                int i25 = bArr[i24] & 255;
                if (i19 == 0 && i21 == 0 && i23 == 0 && i25 == 0) {
                    u0.d.C2(0);
                } else if ((l0.c0.f13057g != i19 || l0.c0.f13058h != i21 || l0.c0.f13059i != i23 || l0.c0.f13060j != i25) && u0.b.f17342o == 0) {
                    u0.d.C2(1);
                    l0.c0.f13061k = 4;
                    l0.b0.b(l0.c0.f13062l);
                }
                l0.c0.f13057g = i19;
                l0.c0.f13058h = i21;
                l0.c0.f13059i = i23;
                l0.c0.f13060j = i25;
                u0.d.D2(l0.c0.M0(bArr[i18] & 255));
                u0.d.E2(l0.c0.M0(bArr[i20] & 255));
                u0.d.F2(l0.c0.M0(bArr[i22] & 255));
                u0.d.G2(l0.c0.M0(bArr[i24] & 255));
                break;
            case 36:
                int i26 = bArr[i2 + 2] & 255;
                int i27 = bArr[i2 + 3] & 255;
                int i28 = bArr[i2 + 4] & 255;
                st.z0(10, (i26 >> 7) & 1);
                st.z0(11, (i26 >> 6) & 1);
                st.z0(12, (i26 >> 5) & 1);
                st.z0(13, (i26 >> 3) & 1);
                st.z0(62, (i26 >> 2) & 1);
                st.z0(16, (i26 >> 1) & 1);
                st.z0(65, i26 & 1);
                int i29 = i27 & 255;
                if (i29 != 1) {
                    if (i29 == 2) {
                        i4 = 0;
                        i6 = 1;
                    } else if (i29 == 3) {
                        i4 = 0;
                        i6 = 0;
                        i5 = 1;
                    } else if (i29 != 4) {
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
                st.z0(21, i28 & 255);
                if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
                    st.z0(27, bArr[i2 + 6] & 255);
                    st.z0(28, bArr[i2 + 5] & 255);
                } else {
                    st.z0(27, bArr[i2 + 5] & 255);
                    st.z0(28, bArr[i2 + 6] & 255);
                }
                int i30 = i2 + 8;
                st.z0(15, (bArr[i30] >> 0) & 1);
                st.z0(53, (bArr[i30] >> 1) & 1);
                break;
        }
    }

    @Override // k0.nt
    public void W2() {
        u0.c.f17381m.d(l0.c0.f13064n);
        l0.b0.p0(l0.c0.f13065o);
        st.r0(this.f9912h);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 137) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 == 0) {
            z.k.s(227, 144, 1, iArr[0]);
            return;
        }
        if (i2 == 1) {
            z.k.s(227, 200, 2, iArr[0], iArr[1]);
        } else if (i2 == 2) {
            z.k.s(227, 138, 2, iArr[0], iArr[1]);
        } else {
            if (i2 != 3) {
                return;
            }
            z.k.s(227, 202, 2, iArr[0], iArr[1]);
        }
    }
}
