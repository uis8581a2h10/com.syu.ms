package k0;

import android.net.dhcp.DhcpPacket;
import android.opengl.GLES10;
import android.os.SystemProperties;
import android.provider.CalendarContract;
import android.text.format.DateFormat;
import android.text.format.Time;
import app.App;

/* JADX INFO: loaded from: classes2.dex */
public class gf extends nt {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5673b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f5674c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f5675d = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 4}, new int[]{4, 3}, new int[]{5, 12}, new int[]{7, 2}, new int[]{9, 18}, new int[]{10, 26}, new int[]{11, 13}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Runnable f5676e = new a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f5677f = 0.0f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f5678g = 255;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f5679h = 255;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f5680i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f5681j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Runnable f5682k = new b();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Time time = new Time(Time.getCurrentTimezone());
            time.setToNow();
            z.k.s(227, -31, 2, ((((byte) (!DateFormat.is24HourFormat(App.c()) ? 1 : 0)) << 7) & 128) | (((byte) time.hour) & DhcpPacket.DHCP_DOMAIN_NAME), (byte) time.minute);
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            gf.this.f5677f = u0.b.f17354s0;
            gf.this.f5681j = u0.b.f17356t0;
            if (gf.this.f5677f > 360.0f) {
                gf.d3(gf.this, 360.0f);
            }
            if (gf.this.f5677f < 0.0f) {
                gf.d3(gf.this, 360.0f);
                gf gfVar = gf.this;
                gfVar.f5677f = 360.0f - Math.abs(gfVar.f5677f);
            }
            if ((gf.this.f5677f <= 22.5d && gf.this.f5677f >= 0.0f) || (gf.this.f5677f >= 337.5d && gf.this.f5677f <= 360.0f)) {
                gf.this.f5679h = 48;
            } else if (gf.this.f5677f > 22.5d && gf.this.f5677f < 67.5d) {
                gf.this.f5679h = 96;
            } else if (gf.this.f5677f >= 67.5d && gf.this.f5677f <= 112.5d) {
                gf.this.f5679h = 0;
            } else if (gf.this.f5677f > 112.5d && gf.this.f5677f < 157.5d) {
                gf.this.f5679h = 64;
            } else if (gf.this.f5677f >= 157.5d && gf.this.f5677f <= 202.5d) {
                gf.this.f5679h = 16;
            } else if (gf.this.f5677f > 202.5d && gf.this.f5677f < 247.5d) {
                gf.this.f5679h = 80;
            } else if (gf.this.f5677f >= 247.5d && gf.this.f5677f <= 292.5d) {
                gf.this.f5679h = 32;
            } else if (gf.this.f5677f <= 292.5d || gf.this.f5677f >= 337.5d) {
                gf.this.f5679h = 240;
            } else {
                gf.this.f5679h = 112;
            }
            if (gf.this.f5681j == gf.this.f5680i && gf.this.f5679h == gf.this.f5678g) {
                return;
            }
            z.k.s(227, -55, 3, gf.this.f5679h, (gf.this.f5681j >> 8) & 255, gf.this.f5681j & 255);
            st.z0(142, gf.this.f5681j);
            gf gfVar2 = gf.this;
            gfVar2.f5680i = gfVar2.f5681j;
            gf gfVar3 = gf.this;
            gfVar3.f5678g = gfVar3.f5679h;
        }
    }

    public static int a3(int i2) {
        if (i2 < 1 || i2 > 14) {
            return 15;
        }
        return (i2 * 2) / 3;
    }

    public static /* synthetic */ float d3(gf gfVar, float f2) {
        float f3 = gfVar.f5677f % f2;
        gfVar.f5677f = f3;
        return f3;
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void S2() {
        u0.c.f17381m.a(l0.c0.f13064n, 1);
        int i2 = pt.f9195c;
        if (i2 == 169) {
            ot otVar = this.f8513a;
            otVar.f8824a = new String[]{"com.syu.canbus"};
            otVar.f8828e = 1;
            otVar.f8829f = 1;
            otVar.f8835l = 0;
            otVar.f8830g = 1;
            otVar.f8832i = 0;
            return;
        }
        if (i2 == 249) {
            ot otVar2 = this.f8513a;
            otVar2.f8824a = new String[]{"com.syu.canbus"};
            otVar2.f8828e = 1;
            otVar2.f8829f = 0;
            otVar2.f8835l = 0;
            otVar2.f8830g = 0;
            otVar2.f8832i = 0;
            o1.h.f16860a.a(this.f5682k, 1);
            o1.h.f16862c.a(this.f5682k, 1);
            st.A(this.f5676e);
            return;
        }
        if (i2 != 250) {
            return;
        }
        ot otVar3 = this.f8513a;
        otVar3.f8824a = new String[]{"com.syu.canbus"};
        otVar3.f8828e = 1;
        otVar3.f8829f = 1;
        otVar3.f8835l = 0;
        otVar3.f8830g = 1;
        otVar3.f8832i = 1;
        o1.h.f16860a.a(this.f5682k, 1);
        o1.h.f16862c.a(this.f5682k, 1);
        st.A(this.f5676e);
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        int i4;
        int i5;
        int i6 = bArr[i2] & 255;
        if (i6 == 1) {
            byte b2 = bArr[i2 + 2];
            byte b3 = bArr[i2 + 3];
            this.f5674c = b2 & 255;
            int i7 = 0;
            while (true) {
                iArr = this.f5675d;
                if (i7 >= iArr.length) {
                    break;
                }
                int i8 = this.f5674c;
                if (i8 == iArr[i7][0]) {
                    if (i8 == 0) {
                        break;
                    }
                    this.f5673b = i7;
                    break;
                }
                i7++;
            }
            int i9 = this.f5674c;
            if (i9 == 32 || i9 == 33) {
                if ((b3 & 255) == 1) {
                    o1.x.C(pt.f9201f, 143, new int[]{1}, null, null);
                }
                return;
            }
            int i10 = b3 & 255;
            if (i10 == 1) {
                if (i7 < iArr.length) {
                    l0.b0.l0(iArr[i7][1], 0);
                    return;
                }
                return;
            } else {
                if (i10 == 0) {
                    int i11 = this.f5673b;
                    if (i11 < iArr.length && i11 != 255) {
                        l0.b0.l0(iArr[i11][1], 1);
                    }
                    this.f5673b = 255;
                    return;
                }
                return;
            }
        }
        if (i6 == 2) {
            byte b4 = bArr[i2 + 2];
            byte b5 = bArr[i2 + 3];
            int i12 = i2 + 4;
            byte b6 = bArr[i12];
            int i13 = i2 + 5;
            byte b7 = bArr[i13];
            st.z0(10, (b4 >> 7) & 1);
            st.z0(11, (b4 >> 6) & 1);
            st.z0(12, (b4 >> 5) & 1);
            st.z0(13, (b4 >> 3) & 1);
            st.z0(14, (b4 >> 2) & 1);
            st.z0(65, (b4 >> 1) & 1);
            st.z0(16, (b4 >> 0) & 1);
            int i14 = b5 >> 5;
            st.z0(77, i14 & 7);
            st.z0(18, (b5 >> 7) & 1);
            st.z0(19, (b5 >> 6) & 1);
            st.z0(20, i14 & 1);
            st.z0(21, b5 & 31);
            if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
                int i15 = bArr[i13] & 255;
                i4 = bArr[i12] & 255;
                i5 = i15;
            } else {
                i4 = b7;
                i5 = b6;
            }
            int i16 = i5 & 255;
            if (i16 == 0) {
                st.z0(27, -2);
            } else if (i16 == 32) {
                st.z0(27, -3);
            } else {
                st.z0(27, i16);
            }
            int i17 = i4 & 255;
            if (i17 == 0) {
                st.z0(28, -2);
            } else if (i17 == 32) {
                st.z0(28, -3);
            } else {
                st.z0(28, i17);
            }
            int i18 = i2 + 8;
            st.z0(44, bArr[i18] & DhcpPacket.DHCP_DOMAIN_NAME);
            st.z0(46, (bArr[i18] >> 4) & 1);
            st.z0(47, (bArr[i18] >> 5) & 1);
            st.z0(43, (bArr[i18] >> 6) & 1);
            st.z0(42, (bArr[i18] >> 7) & 1);
            int i19 = bArr[i2 + 9] & 255;
            if (i19 == 0) {
                st.z0(40, -2);
            } else if (i19 == 32) {
                st.z0(40, -3);
            } else {
                st.z0(40, i19);
            }
            int i20 = bArr[i2 + 7] & 255;
            u0.d.A3((i20 & 128) == 128 ? 1000 - ((i20 & 127) * 10) : (i20 * 10) + CalendarContract.CalendarColumns.CAL_ACCESS_EDITOR);
            return;
        }
        if (i6 == 3) {
            byte b8 = bArr[i2 + 2];
            if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                st.z0(2, (b8 >> 6) & 1);
                st.z0(1, (b8 >> 7) & 1);
            } else {
                st.z0(2, (b8 >> 7) & 1);
                st.z0(1, (b8 >> 6) & 1);
            }
            st.z0(4, (b8 >> 5) & 1);
            st.z0(3, (b8 >> 4) & 1);
            st.z0(5, (b8 >> 3) & 1);
            return;
        }
        if (i6 == 4) {
            st.z0(98, bArr[i2 + 2] & 255);
            st.z0(99, bArr[i2 + 3] & 255);
            st.z0(100, 255 & bArr[i2 + 4]);
            int i21 = i2 + 5;
            st.z0(101, (bArr[i21] >> 0) & 1);
            st.z0(102, (bArr[i21] >> 1) & 1);
            int i22 = i2 + 6;
            st.z0(103, (bArr[i22] >> 0) & 3);
            st.z0(104, (bArr[i22] >> 2) & 1);
            st.z0(105, (bArr[i22] >> 3) & 1);
            st.z0(106, (bArr[i22] >> 4) & 1);
            st.z0(107, (bArr[i22] >> 5) & 1);
            st.z0(108, (bArr[i22] >> 6) & 1);
            int i23 = i2 + 7;
            st.z0(109, (bArr[i23] >> 0) & 1);
            st.z0(110, (bArr[i23] >> 1) & 1);
            st.z0(111, (bArr[i23] >> 2) & 1);
            return;
        }
        if (i6 == 6) {
            st.i(bArr[i2 + 2], bArr[i2 + 3], false, GLES10.GL_CLEAR);
            return;
        }
        if (i6 == 9) {
            int i24 = i2 + 3;
            int i25 = bArr[i24] & 255;
            int i26 = i2 + 4;
            int i27 = bArr[i26] & 255;
            int i28 = i2 + 5;
            int i29 = bArr[i28] & 255;
            int i30 = i2 + 6;
            int i31 = bArr[i30] & 255;
            if (i25 == 0 && i27 == 0 && i29 == 0 && i31 == 0) {
                u0.d.C2(0);
            } else if ((l0.c0.f13057g != i25 || l0.c0.f13058h != i27 || l0.c0.f13059i != i29 || l0.c0.f13060j != i31) && u0.b.f17342o == 0) {
                u0.d.C2(1);
                l0.c0.f13061k = 4;
                l0.b0.b(l0.c0.f13062l);
            }
            l0.c0.f13057g = i25;
            l0.c0.f13058h = i27;
            l0.c0.f13059i = i29;
            l0.c0.f13060j = i31;
            u0.d.D2(a3(bArr[i24] & 255));
            u0.d.E2(a3(bArr[i26] & 255));
            u0.d.F2(a3(bArr[i28] & 255));
            u0.d.G2(a3(bArr[i30] & 255));
            u0.d.R2(a3(bArr[i2 + 7] & 255));
            u0.d.S2(a3(bArr[i2 + 8] & 255));
            u0.d.T2(a3(bArr[i2 + 9] & 255));
            u0.d.U2(a3(bArr[i2 + 10] & 255));
            return;
        }
        if (i6 == 49) {
            st.z0(134, bArr[i2 + 2] & 255);
            st.z0(135, bArr[i2 + 3] & 255);
            st.z0(136, bArr[i2 + 4] & 255);
            st.z0(137, bArr[i2 + 5] & 255);
            st.z0(138, bArr[i2 + 6] & 255);
            st.z0(139, bArr[i2 + 7] & 255);
            st.z0(140, bArr[i2 + 8] & 255);
            st.z0(141, bArr[i2 + 9] & 255);
            return;
        }
        if (i6 == 127) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
            return;
        }
        switch (i6) {
            case 16:
                st.z0(112, ((bArr[i2 + 2] << 8) & 65280) | (bArr[i2 + 3] & 255));
                st.z0(113, bArr[i2 + 4] & 255);
                st.z0(114, bArr[i2 + 5] & 255);
                st.z0(115, bArr[i2 + 6] & 255);
                st.z0(116, bArr[i2 + 7] & 255);
                st.z0(117, bArr[i2 + 8] & 255);
                break;
            case 17:
                st.z0(118, bArr[i2 + 2] & 255);
                st.z0(119, bArr[i2 + 3] & 255);
                st.z0(120, bArr[i2 + 4] & 255);
                break;
            case 18:
                st.z0(121, bArr[i2 + 2] & 255);
                st.z0(122, bArr[i2 + 3] & 255);
                st.z0(123, bArr[i2 + 4] & 255);
                st.z0(124, bArr[i2 + 5] & 255);
                st.z0(125, bArr[i2 + 6] & 255);
                break;
            case 19:
                int i32 = i2 + 2;
                st.z0(126, (bArr[i32] >> 4) & 15);
                st.z0(127, (bArr[i32] >> 0) & 15);
                int i33 = i2 + 3;
                st.z0(128, (bArr[i33] >> 4) & 15);
                st.z0(129, (bArr[i33] >> 0) & 15);
                int i34 = i2 + 4;
                st.z0(130, (bArr[i34] >> 4) & 15);
                st.z0(131, (bArr[i34] >> 0) & 15);
                int i35 = i2 + 5;
                st.z0(132, (bArr[i35] >> 4) & 15);
                st.z0(133, (bArr[i35] >> 0) & 15);
                break;
        }
    }

    @Override // k0.nt
    public void W2() {
        o1.h.f16862c.d(this.f5682k);
        o1.h.f16860a.d(this.f5682k);
        u0.c.f17381m.d(l0.c0.f13064n);
        l0.b0.p0(l0.c0.f13065o);
        st.r0(this.f5676e);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 144) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 == 0) {
            if (iArr == null || iArr.length <= 1) {
                return;
            }
            z.k.s(227, -126, 2, (byte) iArr[0], (byte) iArr[1]);
            return;
        }
        if (i2 == 1) {
            if (iArr == null || iArr.length <= 1) {
                return;
            }
            z.k.s(227, -124, 2, (byte) iArr[0], (byte) iArr[1]);
            return;
        }
        if (i2 == 2 && iArr != null && iArr.length > 1) {
            z.k.s(227, -32, 2, (byte) iArr[0], (byte) iArr[1]);
        }
    }
}
