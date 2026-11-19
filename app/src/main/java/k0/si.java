package k0;

import android.media.videoeditor.MediaProperties;
import android.net.dhcp.DhcpPacket;
import android.os.BatteryStats;
import android.os.SystemProperties;
import android.provider.CalendarContract;

/* JADX INFO: loaded from: classes2.dex */
public class si extends nt {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10239b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f10240c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f10241d = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 3}, new int[]{4, 4}, new int[]{6, 13}, new int[]{9, 26}, new int[]{11, 18}, new int[]{22, 29}, new int[]{23, 12}, new int[]{136, 2}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Runnable f10242e = new a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Runnable f10243f = new b();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f10244g = -1;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.c0.m();
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            switch (pt.f9195c) {
                case 208:
                    z.k.s(227, 226, 1, 0);
                    break;
                case 209:
                    z.k.s(227, 226, 1, 1);
                    break;
                case 210:
                    z.k.s(227, 226, 1, 2);
                    break;
                case 211:
                    z.k.s(227, 226, 1, 3);
                    break;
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
        otVar.f8824a = null;
        otVar.f8828e = 1;
        otVar.f8829f = 0;
        otVar.f8830g = 1;
        otVar.f8833j = 0;
        otVar.f8838o = 1;
        l0.b0.b(this.f10242e);
        w0.e.f17810a.a(this.f10242e, 1);
        u0.c.f17369a.a(this.f10242e, 1);
        u0.c.f17388t.a(this.f10242e, 1);
        u0.c.f17387s.a(this.f10242e, 1);
        st.A(this.f10243f);
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        byte b2 = bArr[i2];
        if (b2 == 29) {
            u0.d.D2(l0.c0.E0(bArr[i2 + 2] & 255));
            u0.d.E2(l0.c0.E0(bArr[i2 + 3] & 255));
            u0.d.F2(l0.c0.E0(bArr[i2 + 4] & 255));
            u0.d.G2(l0.c0.E0(bArr[i2 + 5] & 255));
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
            this.f10240c = b3 & 255;
            int i10 = 0;
            while (true) {
                iArr = this.f10241d;
                if (i10 >= iArr.length) {
                    break;
                }
                int i11 = this.f10240c;
                if (i11 == iArr[i10][0]) {
                    if (i11 == 0) {
                        break;
                    }
                    this.f10239b = i10;
                    break;
                }
                i10++;
            }
            if (this.f10240c == 9) {
                if ((b4 & 255) == 1) {
                    int i12 = h0.c.E;
                    if (i12 == 3 || i12 == 5) {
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
            int i13 = b4 & 255;
            if (i13 == 1) {
                if (i10 < iArr.length) {
                    l0.b0.l0(iArr[i10][1], 0);
                    return;
                }
                return;
            } else {
                if (i13 == 0) {
                    int i14 = this.f10239b;
                    if (i14 < iArr.length) {
                        i4 = 255;
                        if (i14 != 255) {
                            l0.b0.l0(iArr[i14][1], 1);
                        }
                    } else {
                        i4 = 255;
                    }
                    this.f10239b = i4;
                    return;
                }
                return;
            }
        }
        if (b2 == 36) {
            int i15 = bArr[i2 + 2] & 255;
            if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                st.z0(2, (i15 >> 6) & 1);
                st.z0(1, (i15 >> 7) & 1);
            } else {
                st.z0(2, (i15 >> 7) & 1);
                st.z0(1, (i15 >> 6) & 1);
            }
            st.z0(4, (i15 >> 5) & 1);
            st.z0(3, (i15 >> 4) & 1);
            st.z0(5, (i15 >> 3) & 1);
            st.z0(0, (i15 >> 0) & 1);
            return;
        }
        if (b2 == 41) {
            int i16 = i2 + 3;
            if ((bArr[i16] & 128) != 0) {
                st.j(bArr[i2 + 2], bArr[i16] & DhcpPacket.DHCP_DOMAIN_NAME, 0, MediaProperties.HEIGHT_360);
                return;
            } else {
                int i17 = 4096 - ((bArr[i2 + 2] & 255) | ((bArr[i16] << 8) & BatteryStats.HistoryItem.STATE_PHONE_STATE_MASK));
                st.i(i17 & 255, (i17 >> 8) & 15, true, MediaProperties.HEIGHT_360);
                return;
            }
        }
        if (b2 == 48) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
            return;
        }
        if (b2 == 53) {
            st.z0(1032, (bArr[i2 + 3] & 255) | ((bArr[i2 + 2] & 255) << 8));
            return;
        }
        if (b2 != 85) {
            return;
        }
        int i18 = i2 + 2;
        byte b5 = bArr[i18];
        int i19 = i2 + 3;
        byte b6 = bArr[i19];
        byte b7 = bArr[i2 + 4];
        byte b8 = bArr[i2 + 5];
        byte b9 = bArr[i2 + 6];
        if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
            i6 = b5;
            i5 = b6;
            i6 = bArr[i19] & 255;
            i5 = bArr[i18] & 255;
        }
        i6 = b5;
        i5 = b6;
        int i20 = i6 & 255;
        if (i6 == 16) {
            st.z0(27, -2);
        } else if (i6 == 80) {
            st.z0(27, -3);
        } else if (i6 < 32 || i6 > 64) {
            st.z0(27, -1);
        } else {
            st.z0(27, i20);
        }
        int i21 = i5 & 255;
        if (i5 == 16) {
            st.z0(28, -2);
        } else if (i5 == 80) {
            st.z0(28, -3);
        } else if (i5 < 32 || i5 > 64) {
            st.z0(28, -1);
        } else {
            st.z0(28, i21);
        }
        st.z0(21, (b7 >> 0) & 15);
        int i22 = (b7 >> 4) & 15;
        st.z0(77, i22);
        switch (i22) {
            case 1:
                i7 = 0;
                i8 = 0;
                i9 = 1;
                break;
            case 2:
                i7 = 0;
                i9 = 1;
                i8 = i9;
                break;
            case 3:
                i7 = 0;
                i9 = 0;
                i8 = 1;
                break;
            case 4:
                i9 = 0;
                i7 = 1;
                i8 = 1;
                break;
            case 5:
                i8 = 0;
                i7 = 1;
                i9 = 1;
                break;
            case 6:
                i9 = 0;
                i8 = 0;
                i7 = 1;
                break;
            case 7:
                i7 = 1;
                i9 = i7;
                i8 = i9;
                break;
            default:
                i7 = 0;
                i9 = i7;
                i8 = i9;
                break;
        }
        st.z0(18, i7);
        st.z0(19, i9);
        st.z0(20, i8);
        st.z0(71, (b8 >> 6) & 1);
        st.z0(70, (b8 >> 7) & 1);
        st.z0(13, (b9 >> 0) & 1);
        st.z0(11, (b9 >> 1) & 1);
        st.z0(14, (b9 >> 2) & 1);
        st.z0(12, (b9 >> 3) & 1);
        st.z0(36, (b9 >> 5) & 1);
        st.z0(16, (b9 >> 6) & 1);
        st.z0(15, (b9 >> 7) & 1);
        int i23 = i2 + 7;
        if ((bArr[i23] & 255) == 255) {
            u0.d.A3(0);
        } else {
            u0.d.A3(((bArr[i23] & 255) * 10) + CalendarContract.CalendarColumns.CAL_ACCESS_EDITOR);
        }
    }

    @Override // k0.nt
    public void W2() {
        l0.b0.p0(this.f10242e);
        w0.e.f17810a.d(this.f10242e);
        u0.c.f17369a.d(this.f10242e);
        u0.c.f17388t.d(this.f10242e);
        u0.c.f17387s.d(this.f10242e);
        st.r0(this.f10243f);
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
        if (i2 == 0 && iArr != null && iArr.length > 0) {
            a3(iArr[0]);
        }
    }

    public final void a3(int i2) {
        int i3 = (this.f10244g + 1) % 2;
        this.f10244g = i3;
        int[] iArr = new int[7];
        iArr[0] = 227;
        iArr[1] = 51;
        iArr[2] = 4;
        iArr[3] = (byte) i2;
        iArr[4] = i3 == 0 ? 34 : 204;
        iArr[5] = 0;
        iArr[6] = 0;
        z.k.s(iArr);
    }
}
