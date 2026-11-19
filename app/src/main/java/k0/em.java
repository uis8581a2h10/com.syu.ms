package k0;

import android.content.Intent;
import android.os.SystemProperties;
import android.text.format.Time;
import app.App;

/* JADX INFO: loaded from: classes2.dex */
public class em extends nt {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static int f4912m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static int f4913n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static int f4914o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static int f4915p;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4917c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f4920f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4916b = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4918d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int[][] f4919e = {new int[]{1, 7}, new int[]{2, 8}, new int[]{7, 2}, new int[]{8, 13}, new int[]{9, 18}, new int[]{10, 26}, new int[]{19, 3}, new int[]{20, 4}, new int[]{21, 1}, new int[]{22, 1}, new int[]{23, 54}, new int[]{24, 5}, new int[]{135, 12}};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public o1.g0 f4921g = new o1.g0(getClass().getSimpleName(), 32);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f4922h = 1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f4923i = 2;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f4924j = 3;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f4925k = 4;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Runnable f4926l = new a();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Time time = new Time(Time.getCurrentTimezone());
            time.setToNow();
            z.k.s(227, -58, 6, 0, 0, 0, (byte) time.hour, (byte) time.minute, 0);
        }
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void S2() {
        this.f4920f = (pt.f9191a >> 16) & 65535;
        u0.c.f17381m.a(l0.c0.f13064n, 1);
        ot otVar = this.f8513a;
        otVar.f8824a = new String[]{"com.syu.canbus"};
        otVar.f8828e = 1;
        otVar.f8829f = 1;
        otVar.f8830g = 1;
        otVar.f8831h = 0;
        otVar.f8832i = 0;
        otVar.f8835l = 0;
        st.A(this.f4926l);
        this.f4921g.a();
        d3(this.f4921g.b(1, 0));
        e3(this.f4921g.b(2, 0));
        c3(this.f4921g.b(3, 0));
        f3(this.f4921g.b(4, 0));
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        byte b2 = bArr[i2];
        if (b2 == 29) {
            int i4 = i2 + 2;
            int i5 = bArr[i4] & 255;
            int i6 = i2 + 3;
            int i7 = bArr[i6] & 255;
            int i8 = i2 + 4;
            int i9 = bArr[i8] & 255;
            int i10 = i2 + 5;
            int i11 = 255 & bArr[i10];
            if (i5 == 0 && i7 == 0 && i9 == 0 && i11 == 0) {
                u0.d.C2(0);
            } else if ((l0.c0.f13057g != i5 || l0.c0.f13058h != i7 || l0.c0.f13059i != i9 || l0.c0.f13060j != i11) && u0.b.f17342o == 0) {
                u0.d.C2(1);
                l0.c0.f13061k = 4;
                l0.b0.b(l0.c0.f13062l);
            }
            l0.c0.f13057g = i5;
            l0.c0.f13058h = i7;
            l0.c0.f13059i = i9;
            l0.c0.f13060j = i11;
            u0.d.D2(l0.c0.e1(bArr[i4]));
            u0.d.E2(l0.c0.e1(bArr[i6]));
            u0.d.F2(l0.c0.e1(bArr[i8]));
            u0.d.G2(l0.c0.e1(bArr[i10]));
            return;
        }
        if (b2 == 30) {
            u0.d.R2(l0.c0.e1(bArr[i2 + 2]));
            u0.d.S2(l0.c0.e1(bArr[i2 + 3]));
            u0.d.T2(l0.c0.e1(bArr[i2 + 4]));
            u0.d.U2(l0.c0.e1(bArr[i2 + 5]));
            return;
        }
        if (b2 == 32) {
            byte b3 = bArr[i2 + 2];
            byte b4 = bArr[i2 + 3];
            this.f4918d = b3 & 255;
            int i12 = 0;
            while (true) {
                iArr = this.f4919e;
                if (i12 >= iArr.length) {
                    break;
                }
                int i13 = this.f4918d;
                if (i13 == iArr[i12][0]) {
                    if (i13 == 0) {
                        break;
                    }
                    this.f4917c = i12;
                    break;
                }
                i12++;
            }
            int i14 = b4 & 255;
            if (i14 == 1) {
                if (i12 < iArr.length) {
                    l0.b0.l0(iArr[i12][1], 0);
                    return;
                }
                return;
            } else {
                if (i14 == 0) {
                    int i15 = this.f4917c;
                    if (i15 < iArr.length && i15 != 255) {
                        l0.b0.l0(iArr[i15][1], 1);
                    }
                    this.f4917c = 255;
                    return;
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
        if (b2 == 53) {
            st.z0(104, ((bArr[i2 + 2] << 8) & 65280) | (bArr[i2 + 3] & 255));
            st.z0(105, ((bArr[i2 + 4] << 8) & 65280) | (bArr[i2 + 5] & 255));
            st.z0(106, ((bArr[i2 + 6] << 8) & 65280) | (bArr[i2 + 7] & 255));
            st.z0(107, ((bArr[i2 + 8] << 8) & 65280) | (bArr[i2 + 9] & 255));
            st.z0(108, ((bArr[i2 + 10] << 8) & 65280) | (bArr[i2 + 11] & 255));
            st.z0(109, ((bArr[i2 + 12] << 8) & 65280) | (bArr[i2 + 13] & 255));
            st.z0(110, bArr[i2 + 15] & 255);
            int i16 = bArr[i2 + 14] & 255;
            u0.d.A3((i16 & 128) != 0 ? 1000 - ((i16 & 127) * 10) : (i16 * 10) + 1000);
            return;
        }
        if (b2 == 56) {
            int i17 = i2 + 2;
            st.z0(111, (bArr[i17] >> 7) & 1);
            st.z0(112, (bArr[i17] >> 4) & 7);
            st.z0(113, (bArr[i17] >> 3) & 1);
            st.z0(114, (bArr[i17] >> 2) & 1);
            st.z0(115, (bArr[i17] >> 0) & 3);
            int i18 = i2 + 3;
            st.z0(116, (bArr[i18] >> 7) & 1);
            st.z0(117, (bArr[i18] >> 6) & 1);
            return;
        }
        if (b2 == 98) {
            int i19 = i2 + 2;
            st.z0(118, bArr[i19] & 255);
            if (this.f4916b != (bArr[i19] & 255)) {
                int i20 = bArr[i19] & 255;
                this.f4916b = i20;
                if (i20 == 3 && u0.b.D == 13) {
                    l0.b0.l0(5, 0);
                    l0.b0.l0(5, 1);
                    u0.b.f17306c.c(0);
                } else if (i20 == 1) {
                    b3();
                } else if (i20 == 2) {
                    a3();
                }
            }
            int i21 = bArr[i19] & 255;
            if (i21 != 1) {
                if (i21 != 2) {
                    return;
                }
                st.z0(130, (bArr[i2 + 4] >> 0) & 15);
                int i22 = i2 + 5;
                st.z0(131, (bArr[i22] >> 4) & 15);
                st.z0(132, (bArr[i22] >> 0) & 15);
                st.z0(133, ((bArr[i2 + 7] << 8) & 65280) | (bArr[i2 + 6] & 255));
                st.z0(134, bArr[i2 + 8] & 255);
                st.z0(135, bArr[i2 + 9] & 255);
                return;
            }
            int i23 = i2 + 3;
            if ((bArr[i23] & 255) == 0) {
                st.z0(119, bArr[i2 + 4] & 255);
                int i24 = i2 + 5;
                st.z0(128, (bArr[i24] >> 7) & 1);
                st.z0(129, (bArr[i24] >> 5) & 1);
                st.z0(127, (bArr[i24] >> 0) & 15);
                st.z0(120, (bArr[i2 + 6] & 255) | ((bArr[i2 + 7] << 8) & 65280));
                return;
            }
            if ((bArr[i23] & 255) == 1) {
                st.z0(121, ((bArr[i2 + 6] << 8) & 65280) | (bArr[i2 + 5] & 255));
                st.z0(122, ((bArr[i2 + 8] << 8) & 65280) | (bArr[i2 + 7] & 255));
                st.z0(123, ((bArr[i2 + 10] << 8) & 65280) | (bArr[i2 + 9] & 255));
                st.z0(124, ((bArr[i2 + 12] << 8) & 65280) | (bArr[i2 + 11] & 255));
                st.z0(125, ((bArr[i2 + 14] << 8) & 65280) | (bArr[i2 + 13] & 255));
                st.z0(126, (bArr[i2 + 15] & 255) | ((bArr[i2 + 16] << 8) & 65280));
                return;
            }
            return;
        }
        if (b2 != 40) {
            if (b2 == 41) {
                st.i(bArr[i2 + 2], bArr[i2 + 3], false, 480);
                return;
            }
            if (b2 == 48) {
                st.M(new String(bArr, i2 + 2, i3 - 2));
                return;
            }
            if (b2 != 49) {
                return;
            }
            st.z0(98, bArr[i2 + 2] & 255);
            st.z0(99, bArr[i2 + 3] & 255);
            st.z0(100, bArr[i2 + 4] & 255);
            st.z0(101, bArr[i2 + 5] & 255);
            st.z0(102, bArr[i2 + 6] & 255);
            st.z0(103, bArr[i2 + 7] & 255);
            st.z0(136, bArr[i2 + 8] & 255);
            return;
        }
        int i25 = i2 + 2;
        st.z0(10, (bArr[i25] >> 7) & 1);
        st.z0(11, (bArr[i25] >> 6) & 1);
        st.z0(12, (bArr[i25] >> 5) & 1);
        st.z0(13, (bArr[i25] >> 3) & 1);
        st.z0(65, (bArr[i25] >> 1) & 1);
        st.z0(16, (bArr[i25] >> 0) & 1);
        int i26 = i2 + 3;
        st.z0(77, (bArr[i26] >> 5) & 7);
        st.z0(18, (bArr[i26] >> 7) & 1);
        st.z0(19, (bArr[i26] >> 6) & 1);
        st.z0(20, (bArr[i26] >> 5) & 1);
        st.z0(21, (bArr[i26] >> 0) & 15);
        if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
            int i27 = i2 + 4;
            if ((bArr[i27] & 255) == 0) {
                st.z0(28, -2);
            } else if ((bArr[i27] & 255) == 255) {
                st.z0(28, -3);
            } else if ((bArr[i27] & 255) == 127) {
                st.z0(28, -1);
            } else {
                st.z0(28, bArr[i27] & 255);
            }
            int i28 = i2 + 5;
            if ((bArr[i28] & 255) == 0) {
                st.z0(27, -2);
                return;
            }
            if ((bArr[i28] & 255) == 255) {
                st.z0(27, -3);
                return;
            } else if ((bArr[i28] & 255) == 127) {
                st.z0(27, -1);
                return;
            } else {
                st.z0(27, bArr[i28] & 255);
                return;
            }
        }
        int i29 = i2 + 4;
        if ((bArr[i29] & 255) == 0) {
            st.z0(27, -2);
        } else if ((bArr[i29] & 255) == 255) {
            st.z0(27, -3);
        } else if ((bArr[i29] & 255) == 127) {
            st.z0(27, -1);
        } else {
            st.z0(27, bArr[i29] & 255);
        }
        int i30 = i2 + 5;
        if ((bArr[i30] & 255) == 0) {
            st.z0(28, -2);
            return;
        }
        if ((bArr[i30] & 255) == 255) {
            st.z0(28, -3);
        } else if ((bArr[i30] & 255) == 127) {
            st.z0(28, -1);
        } else {
            st.z0(28, bArr[i30] & 255);
        }
    }

    @Override // k0.nt
    public void W2() {
        u0.c.f17381m.d(l0.c0.f13064n);
        l0.b0.p0(l0.c0.f13065o);
        st.r0(this.f4926l);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 141) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 == 0) {
            z.k.s(227, 132, 2, iArr[0], iArr[1]);
            return;
        }
        if (i2 == 1) {
            z.k.s(227, 198, 2, iArr[0], iArr[1]);
            return;
        }
        if (i2 == 2) {
            z.k.s(227, 144, 2, iArr[0], iArr[1]);
            return;
        }
        if (i2 != 3) {
            return;
        }
        int i3 = iArr[0];
        if (i3 == 1) {
            d3(iArr[1]);
            return;
        }
        if (i3 == 2) {
            e3(iArr[1]);
        } else if (i3 == 3) {
            c3(iArr[1]);
        } else {
            if (i3 != 4) {
                return;
            }
            f3(iArr[1]);
        }
    }

    public final void a3() {
        try {
            Intent intent = new Intent();
            intent.setClassName("com.syu.canbus", "com.syu.carinfo.ford.LZSubaruCarCd");
            intent.addCategory(Intent.CATEGORY_DEFAULT);
            intent.setFlags(268435456);
            App.c().startActivity(intent);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void b3() {
        try {
            Intent intent = new Intent();
            intent.setClassName("com.syu.canbus", "com.syu.carinfo.ford.LZSubaruCarRadioAct");
            intent.addCategory(Intent.CATEGORY_DEFAULT);
            intent.setFlags(268435456);
            App.c().startActivity(intent);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void c3(int i2) {
        f4914o = i2;
        st.z0(139, i2);
        int iB = this.f4921g.b(3, 0);
        int i3 = f4914o;
        if (iB != i3) {
            this.f4921g.g(3, i3);
        }
    }

    public final void d3(int i2) {
        if (i2 < 0) {
            i2 = 0;
        } else if (i2 > 1) {
            i2 = 1;
        }
        f4912m = i2;
        st.z0(137, i2);
        int iB = this.f4921g.b(1, 0);
        int i3 = f4912m;
        if (iB != i3) {
            this.f4921g.g(1, i3);
        }
    }

    public final void e3(int i2) {
        if (i2 < 0) {
            i2 = 0;
        } else if (i2 > 2) {
            i2 = 2;
        }
        f4913n = i2;
        st.z0(138, i2);
        int iB = this.f4921g.b(2, 0);
        int i3 = f4913n;
        if (iB != i3) {
            this.f4921g.g(2, i3);
        }
    }

    public final void f3(int i2) {
        f4915p = i2;
        st.z0(140, i2);
        int iB = this.f4921g.b(4, 0);
        int i3 = f4915p;
        if (iB != i3) {
            this.f4921g.g(4, i3);
        }
    }
}
