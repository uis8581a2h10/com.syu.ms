package k0;

import android.media.videoeditor.MediaProperties;
import android.os.SystemProperties;
import android.provider.CalendarContract;
import util.log.LogType;

/* JADX INFO: loaded from: classes2.dex */
public class mq extends nt {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f8134b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f8135c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f8136d = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 4}, new int[]{4, 3}, new int[]{8, 13}, new int[]{9, 18}, new int[]{22, 29}, new int[]{136, 2}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f8137e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Runnable f8138f = new a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Runnable f8139g = new b();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int[] f8140h = {34, 204};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f8141i = 0;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.b0.b(mq.this.f8139g);
            mq.this.f8137e = 5;
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            mq mqVar = mq.this;
            int i2 = mqVar.f8137e - 1;
            mqVar.f8137e = i2;
            if (i2 <= 0) {
                l0.b0.p0(mqVar.f8139g);
                mq.this.f8137e = 5;
                return;
            }
            z.k.s(227, 129, 1, u0.b.f17301a0);
            if (u0.b.f17301a0 == 1) {
                int i3 = pt.f9191a;
                if (i3 == 13631942) {
                    z.k.s(227, 226, 2, 1, 0);
                } else {
                    if (i3 != 13697478) {
                        return;
                    }
                    z.k.s(227, 226, 2, 0, 0);
                }
            }
        }
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void O2(int[] iArr) {
        if (iArr == null || iArr.length < 2) {
            return;
        }
        int i2 = iArr[0];
        a.f.p().t(LogType.CANBUS, "Air codeCmd = " + iArr[0] + "      value = " + iArr[1]);
    }

    @Override // k0.nt
    public void S2() {
        u0.c.f17381m.a(this.f8138f, 1);
        ot otVar = this.f8513a;
        otVar.f8824a = new String[]{"com.syu.canbus"};
        otVar.f8828e = 1;
        otVar.f8829f = 1;
        otVar.f8830g = 1;
        otVar.f8832i = 1;
        otVar.f8835l = 0;
        otVar.f8825b = 0;
        otVar.f8826c = 0;
        otVar.f8827d = 0;
        otVar.f8838o = 0;
        otVar.f8831h = 0;
        otVar.f8839p = 0;
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        int i4;
        int i5;
        int i6;
        int i7;
        byte b2 = bArr[i2];
        if (b2 == 29) {
            int i8 = i2 + 2;
            int i9 = bArr[i8] & 255;
            int i10 = i2 + 3;
            int i11 = bArr[i10] & 255;
            int i12 = bArr[i2 + 4] & 255;
            int i13 = bArr[i2 + 5] & 255;
            if (i9 == 0 && i11 == 0 && i12 == 0 && i13 == 0) {
                u0.d.C2(0);
            } else if (l0.c0.f13057g != i9 || l0.c0.f13058h != i11 || l0.c0.f13059i != i12 || l0.c0.f13060j != i13) {
                u0.d.C2(1);
                l0.c0.f13061k = 5;
                l0.b0.b(l0.c0.f13062l);
            }
            l0.c0.f13057g = i9;
            l0.c0.f13058h = i11;
            l0.c0.f13059i = i12;
            l0.c0.f13060j = i13;
            u0.d.D2(l0.c0.E0(bArr[i8] & 255));
            u0.d.E2(l0.c0.E0(bArr[i2 + 7] & 255));
            u0.d.F2(l0.c0.E0(bArr[i2 + 8] & 255));
            u0.d.G2(l0.c0.E0(bArr[i10] & 255));
            return;
        }
        if (b2 == 30) {
            u0.d.R2(l0.c0.E0(bArr[i2 + 2] & 255));
            u0.d.S2(l0.c0.E0(bArr[i2 + 3] & 255));
            u0.d.T2(l0.c0.E0(bArr[i2 + 4] & 255));
            u0.d.U2(l0.c0.E0(bArr[i2 + 5] & 255));
            return;
        }
        if (b2 == 32) {
            byte b3 = bArr[i2 + 2];
            byte b4 = bArr[i2 + 3];
            this.f8135c = b3 & 255;
            int i14 = 0;
            while (true) {
                iArr = this.f8136d;
                if (i14 >= iArr.length) {
                    break;
                }
                int i15 = this.f8135c;
                if (i15 == iArr[i14][0]) {
                    if (i15 == 0) {
                        break;
                    }
                    this.f8134b = i14;
                    break;
                }
                i14++;
            }
            if (this.f8135c == 9) {
                if ((b4 & 255) == 1) {
                    int i16 = h0.c.E;
                    if (i16 == 3 || i16 == 5) {
                        l0.b0.l0(26, 0);
                        l0.b0.l0(26, 1);
                        return;
                    } else {
                        l0.b0.l0(18, 0);
                        l0.b0.l0(18, 1);
                        return;
                    }
                }
                return;
            }
            int i17 = b4 & 255;
            if (i17 == 1) {
                if (i14 < iArr.length) {
                    l0.b0.l0(iArr[i14][1], 0);
                    return;
                }
                return;
            } else {
                if (i17 == 0) {
                    int i18 = this.f8134b;
                    if (i18 < iArr.length) {
                        i4 = 255;
                        if (i18 != 255) {
                            l0.b0.l0(iArr[i18][1], 1);
                        }
                    } else {
                        i4 = 255;
                    }
                    this.f8134b = i4;
                    return;
                }
                return;
            }
        }
        if (b2 == 36) {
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
            st.z0(0, (b5 >> 0) & 1);
            return;
        }
        if (b2 == 41) {
            st.i(bArr[i2 + 2] & 255, bArr[i2 + 3] & 255, true, MediaProperties.HEIGHT_360);
            return;
        }
        if (b2 == 48) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
            return;
        }
        if (b2 == 53) {
            st.z0(1031, bArr[i2 + 4] & 255);
            st.z0(1032, (bArr[i2 + 3] & 255) | ((bArr[i2 + 2] << 8) & 65280));
            return;
        }
        if (b2 != 85) {
            return;
        }
        int i19 = i2 + 2;
        int i20 = bArr[i19] & 255;
        int i21 = i2 + 3;
        int i22 = bArr[i21] & 255;
        if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
            i20 = bArr[i21] & 255;
            i22 = bArr[i19] & 255;
        }
        if (i20 == 16) {
            st.z0(27, -2);
        } else if (i20 != 80) {
            st.z0(27, i20);
        } else {
            st.z0(27, -3);
        }
        if (i22 == 16) {
            st.z0(28, -2);
        } else if (i22 != 80) {
            st.z0(28, i22);
        } else {
            st.z0(28, -3);
        }
        int i23 = i2 + 4;
        switch ((bArr[i23] >> 4) & 15) {
            case 1:
                i5 = 0;
                i6 = 0;
                i7 = 1;
                break;
            case 2:
                i5 = 0;
                i7 = 1;
                i6 = i7;
                break;
            case 3:
                i5 = 0;
                i7 = 0;
                i6 = 1;
                break;
            case 4:
                i7 = 0;
                i5 = 1;
                i6 = 1;
                break;
            case 5:
                i6 = 0;
                i5 = 1;
                i7 = 1;
                break;
            case 6:
                i7 = 0;
                i6 = 0;
                i5 = 1;
                break;
            case 7:
                i5 = 1;
                i7 = i5;
                i6 = i7;
                break;
            default:
                i5 = 0;
                i7 = i5;
                i6 = i7;
                break;
        }
        st.z0(18, i5);
        st.z0(19, i7);
        st.z0(20, i6);
        st.z0(21, (bArr[i23] >> 0) & 15);
        if (!SystemProperties.getBoolean("persist.fyt.showduduair", false) && ((bArr[i2 + 5] >> 6) & 1) == 1) {
            if (!st.j0().equals("com.syu.carinfo.air.Air_Activity_All_NewAdd_HP")) {
                l0.b0.l0(62, 0);
                l0.b0.l0(62, 1);
            } else if (st.j0().equals("com.syu.carinfo.air.Air_Activity_All_NewAdd_HP")) {
                l0.b0.l0(6, 0);
                l0.b0.l0(6, 1);
            }
        }
        st.z0(37, (bArr[i2 + 5] >> 7) & 1);
        int i24 = i2 + 6;
        st.z0(13, (bArr[i24] >> 0) & 1);
        st.z0(11, (bArr[i24] >> 1) & 1);
        st.z0(62, (bArr[i24] >> 2) & 1);
        st.z0(12, (bArr[i24] >> 3) & 1);
        st.z0(53, (bArr[i24] >> 4) & 1);
        st.z0(16, (bArr[i24] >> 6) & 1);
        st.z0(15, (bArr[i24] >> 7) & 1);
        int i25 = bArr[i19] & 255;
        if (i25 == 0 || i25 == 255) {
            u0.d.A3(0);
        } else {
            u0.d.A3((i25 * 10) + CalendarContract.CalendarColumns.CAL_ACCESS_EDITOR);
        }
    }

    @Override // k0.nt
    public void W2() {
        u0.c.f17381m.d(this.f8138f);
        l0.b0.p0(this.f8139g);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 98) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 != 0) {
            return;
        }
        z.k.s(227, 51, 4, iArr[0], this.f8140h[this.f8141i % 2], 0, 0);
        int i3 = this.f8141i + 1;
        this.f8141i = i3;
        this.f8141i = i3 % 2;
    }
}
