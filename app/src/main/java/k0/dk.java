package k0;

import android.bluetooth.BluetoothClass;
import android.media.MediaPlayer;
import android.net.dhcp.DhcpPacket;
import android.os.Process;
import android.os.SystemProperties;
import android.provider.CalendarContract;
import app.App;

/* JADX INFO: loaded from: classes2.dex */
public class dk extends nt {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4409b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4410c = 255;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f4411d = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 12}, new int[]{4, 13}, new int[]{5, 18}, new int[]{6, 26}, new int[]{8, 3}, new int[]{9, 4}, new int[]{12, 2}, new int[]{13, 34}, new int[]{14, 35}, new int[]{15, 29}, new int[]{16, 6}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4412e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f4413f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Runnable f4414g = new a();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Runnable f4415h = new b();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.b0.b(dk.this.f4415h);
            dk.this.f4413f = 5;
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            dk dkVar = dk.this;
            int i2 = dkVar.f4413f - 1;
            dkVar.f4413f = i2;
            if (i2 <= 0) {
                l0.b0.p0(dkVar.f4415h);
                dk.this.f4413f = 5;
            }
            if (u0.b.f17301a0 == 1) {
                switch (pt.f9191a) {
                    case 5833148:
                        z.k.s(227, 2, 36, 2, 81);
                        break;
                    case 5898684:
                        z.k.s(227, 2, 36, 3, 81);
                        break;
                    case 5964220:
                        z.k.s(227, 2, 36, 4, 81);
                        break;
                    case 6029756:
                        z.k.s(227, 2, 36, 5, 81);
                        break;
                    case 14942651:
                    case 15008187:
                        z.k.s(227, 2, 36, 1, 81);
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
        otVar.f8824a = null;
        otVar.f8828e = 1;
        otVar.f8829f = 0;
        otVar.f8830g = 0;
        otVar.f8838o = 0;
        otVar.f8840q = 0;
        otVar.f8832i = 0;
        otVar.f8831h = 0;
        u0.c.f17381m.a(this.f4414g, 1);
        switch (pt.f9191a) {
            case 5833148:
                ot otVar2 = this.f8513a;
                otVar2.f8824a = new String[]{"com.syu.canbus"};
                otVar2.f8832i = 1;
                break;
            case 5898684:
            case 5964220:
            case 6029756:
                this.f8513a.f8824a = new String[]{"com.syu.canbus"};
                break;
            case 15008187:
                this.f8513a.f8831h = 2;
                break;
        }
        if (App.c().getResources().getConfiguration().orientation == 1) {
            this.f8513a.f8832i = 0;
        }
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
        int i10;
        int i11;
        byte b2 = bArr[i2 + 1];
        if (b2 == -90) {
            st.z0(98, bArr[i2 + 2] & 255);
            st.z0(99, bArr[i2 + 3] & 255);
            st.z0(100, bArr[i2 + 4] & 255);
            st.z0(101, bArr[i2 + 5] & 255);
            st.z0(102, bArr[i2 + 6] & 255);
            st.z0(103, 255 & bArr[i2 + 7]);
            int i12 = i2 + 8;
            st.z0(104, (bArr[i12] >> 1) & 1);
            st.z0(105, (bArr[i12] >> 0) & 1);
            return;
        }
        if (b2 == -24) {
            if (pt.f9191a == 15008187) {
                int i13 = i2 + 5;
                if (this.f4412e != (bArr[i13] & 255)) {
                    this.f4412e = bArr[i13] & 255;
                    if (st.l0()) {
                        if (this.f4412e == 1) {
                            u0.i.l3().h4(131072, true);
                            return;
                        } else {
                            u0.i.l3().h4(131072, false);
                            return;
                        }
                    }
                    if (this.f4412e == 1) {
                        st.a(1);
                        return;
                    } else {
                        st.a(0);
                        return;
                    }
                }
                return;
            }
            return;
        }
        if (b2 == -16) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
            return;
        }
        if (b2 == 17) {
            byte b3 = bArr[i2 + 4];
            byte b4 = bArr[i2 + 5];
            this.f4410c = b3 & 255;
            int i14 = 0;
            while (true) {
                iArr = this.f4411d;
                if (i14 >= iArr.length) {
                    break;
                }
                int i15 = this.f4410c;
                if (i15 == iArr[i14][0]) {
                    if (i15 == 0) {
                        break;
                    }
                    this.f4409b = i14;
                    break;
                }
                i14++;
            }
            int i16 = b4 & 255;
            if (i16 == 1) {
                if (i14 < iArr.length) {
                    l0.b0.l0(iArr[i14][1], 0);
                }
            } else if (i16 == 0) {
                int i17 = this.f4409b;
                if (i17 < iArr.length && i17 != 255) {
                    l0.b0.l0(iArr[i17][1], 1);
                }
                this.f4409b = 255;
            }
            byte b5 = bArr[i2 + 6];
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
            st.i(bArr[i2 + 9] & 255, bArr[i2 + 8] & 255, true, 540);
            return;
        }
        if (b2 != 49) {
            if (b2 != 65) {
                return;
            }
            u0.d.R2(l0.c0.s1(bArr[i2 + 2] & 255));
            u0.d.S2(l0.c0.K0(bArr[i2 + 3] & 255));
            u0.d.T2(l0.c0.K0(bArr[i2 + 4] & 255));
            u0.d.U2(l0.c0.s1(bArr[i2 + 5] & 255));
            int i18 = i2 + 6;
            int i19 = bArr[i18] & 255;
            int i20 = i2 + 7;
            int i21 = bArr[i20] & 255;
            int i22 = i2 + 8;
            int i23 = bArr[i22] & 255;
            int i24 = i2 + 9;
            int i25 = bArr[i24] & 255;
            if (i19 == 255 && i21 == 255 && i23 == 255 && i25 == 255) {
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
            u0.d.D2(l0.c0.s1(bArr[i18] & 255));
            u0.d.E2(l0.c0.K0(bArr[i20] & 255));
            u0.d.F2(l0.c0.K0(bArr[i22] & 255));
            u0.d.G2(l0.c0.s1(bArr[i24] & 255));
            return;
        }
        int i26 = i2 + 2;
        st.z0(10, (bArr[i26] >> 6) & 1);
        st.z0(53, (bArr[i26] >> 5) & 1);
        st.z0(13, (bArr[i26] >> 3) & 1);
        st.z0(62, (bArr[i26] >> 2) & 1);
        int i27 = i2 + 3;
        st.z0(11, (bArr[i27] >> 6) & 1);
        st.z0(12, (bArr[i27] >> 4) & 1);
        int i28 = i2 + 4;
        st.z0(16, (bArr[i28] >> 5) & 1);
        st.z0(65, (bArr[i28] >> 4) & 1);
        st.z0(29, (bArr[i28] >> 0) & 3);
        st.z0(30, (bArr[i28] >> 2) & 3);
        int i29 = i2 + 5;
        st.z0(31, (bArr[i29] >> 4) & 3);
        st.z0(32, (bArr[i29] >> 6) & 3);
        int i30 = i2 + 6;
        int i31 = bArr[i30] & DhcpPacket.DHCP_DOMAIN_NAME;
        if (i31 == 1) {
            i4 = 0;
            i5 = 0;
            i6 = 0;
            i7 = 1;
        } else if (i31 != 3) {
            if (i31 == 5) {
                i7 = 0;
                i4 = 0;
                i5 = 1;
            } else if (i31 != 6) {
                switch (i31) {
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
        st.z0(77, bArr[i30] & DhcpPacket.DHCP_DOMAIN_NAME);
        int i32 = bArr[i30] & DhcpPacket.DHCP_DOMAIN_NAME;
        if (i32 == 1) {
            i8 = 0;
            i9 = 0;
            i10 = 0;
            i11 = 1;
        } else if (i32 != 3) {
            if (i32 == 5) {
                i11 = 0;
                i8 = 0;
                i9 = 1;
            } else if (i32 != 6) {
                switch (i32) {
                    case 11:
                        i11 = 0;
                        i9 = 0;
                        i10 = 0;
                        i8 = 1;
                        break;
                    case 12:
                        i11 = 0;
                        i9 = 0;
                        i8 = 1;
                        i10 = 1;
                        break;
                    case 13:
                        i11 = 0;
                        i10 = 0;
                        i8 = 1;
                        i9 = 1;
                        break;
                    case 14:
                        i11 = 0;
                        i8 = 1;
                        i9 = i8;
                        break;
                    default:
                        i11 = 0;
                        i8 = 0;
                        i9 = i8;
                        break;
                }
            } else {
                i11 = 0;
                i8 = 0;
                i10 = 0;
                i9 = 1;
            }
            i10 = i9;
        } else {
            i11 = 0;
            i8 = 0;
            i9 = 0;
            i10 = 1;
        }
        st.z0(50, i11);
        st.z0(22, i8);
        st.z0(23, i9);
        st.z0(24, i10);
        st.z0(21, bArr[i2 + 7] & 255);
        int i33 = i2 + 8;
        int i34 = bArr[i33] & 255;
        int i35 = i2 + 9;
        int i36 = bArr[i35] & 255;
        if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
            i34 = bArr[i35] & 255;
            i36 = bArr[i33] & 255;
        }
        if (i34 == 254) {
            st.z0(27, -2);
        } else if (i34 == 255) {
            st.z0(27, -3);
        } else {
            st.z0(27, i34 * 5);
        }
        if (i36 == 254) {
            st.z0(28, -2);
        } else if (i36 == 255) {
            st.z0(28, -3);
        } else {
            st.z0(28, i36 * 5);
        }
        int i37 = bArr[i2 + 13] & 255;
        if (i37 == 255 || i37 == 0) {
            u0.d.A3(0);
        } else {
            u0.d.A3((i37 * 5) + CalendarContract.CalendarColumns.CAL_ACCESS_EDITOR);
        }
    }

    @Override // k0.nt
    public void W2() {
        u0.c.f17381m.d(this.f4414g);
        l0.b0.p0(this.f4415h);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 106) {
            return;
        }
        y.e.a(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 == 0) {
            z.k.s(227, 2, 61, iArr[0], iArr[1]);
            return;
        }
        if (i2 == 1) {
            z.k.s(227, 2, 173, iArr[0], iArr[1]);
            return;
        }
        if (i2 == 1003) {
            z.k.s(227, 3, 250, 255, 6, 1);
            a.i.a0(150L);
            z.k.s(227, 3, 250, 255, 6, 0);
            return;
        }
        if (i2 == 1029 && T2(iArr, 2)) {
            int iW = (iArr[1] * Process.MEDIA_RW_GID) / a.f.w();
            int i3 = (iArr[2] * 1000) / a.f.i();
            if (App.c().getResources().getConfiguration().orientation == 1) {
                i3 = (iArr[2] * 1000) / BluetoothClass.Device.PHONE_CORDLESS;
                if (a.f.w() == 1200) {
                    i3 = (iArr[2] * 1000) / MediaPlayer.MEDIA_INFO_TIMED_TEXT_ERROR;
                }
            }
            if (iArr[0] == 0) {
                z.k.s(227, 6, 44, 1, (iW >> 8) & 255, iW & 255, (i3 >> 8) & 255, i3 & 255, 0);
            } else if (iArr[0] == 1) {
                z.k.s(227, 6, 44, 0, (iW >> 8) & 255, iW & 255, (i3 >> 8) & 255, i3 & 255, 0);
            }
        }
    }
}
