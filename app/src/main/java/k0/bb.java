package k0;

import android.bluetooth.BluetoothClass;
import android.net.dhcp.DhcpPacket;
import android.net.wifi.BatchedScanSettings;
import android.os.SystemProperties;
import android.text.format.DateFormat;
import android.text.format.Time;
import app.App;
import java.util.Calendar;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes2.dex */
public class bb extends nt {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3606c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3605b = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3607d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int[][] f3608e = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 4}, new int[]{4, 3}, new int[]{7, 2}, new int[]{9, 18}, new int[]{10, 26}, new int[]{21, 6}, new int[]{22, 29}, new int[]{135, 25}};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Runnable f3609f = new a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Runnable f3610g = new b();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int[] f3611h = {34, 204};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f3612i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Runnable f3613j = new c();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f3614k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f3615l = -1;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            bb bbVar = bb.this;
            int i2 = bbVar.f3605b;
            if (i2 > 0) {
                bbVar.f3605b = i2 - 1;
            }
            if (bbVar.f3605b == 0) {
                bbVar.a3();
            }
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            bb.this.c3();
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Time time = new Time(Time.getCurrentTimezone());
            time.setToNow();
            long millis = time.toMillis(false) / 1000;
            int i2 = !DateFormat.is24HourFormat(App.c()) ? 1 : 0;
            if (bb.this.f3614k == millis && bb.this.f3615l == i2) {
                return;
            }
            bb.this.f3614k = millis;
            bb.this.f3615l = i2;
            z.k.s(227, -58, 4, 1, (byte) time.hour, (byte) time.minute, (byte) ((((byte) (Calendar.getInstance(TimeZone.getDefault()).get(9) == 0 ? 0 : 1)) << 7) | (i2 << 6)));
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
        otVar.f8828e = 0;
        otVar.f8829f = 0;
        otVar.f8830g = 0;
        otVar.f8838o = 0;
        if (pt.a()) {
            st.A(this.f3609f);
            y0.g.f18089d.a(this.f3610g, 1);
            y0.g.f18090e.a(this.f3610g, 1);
            w0.e.f17810a.a(this.f3609f, 1);
            w0.e.f17814e.a(this.f3609f, 1);
        }
        st.A(this.f3613j);
        int i2 = (pt.f9191a >> 16) & 65535;
        if (i2 == 3) {
            z.k.s(227, 51, 5, 0, this.f3611h[this.f3612i % 2], 37, 27, 170);
            z.k.s(227, 51, 5, 0, this.f3611h[this.f3612i % 2], 37, 27, 170);
            z.k.s(227, 51, 5, 0, this.f3611h[this.f3612i % 2], 37, 27, 170);
            int i3 = this.f3612i + 1;
            this.f3612i = i3;
            this.f3612i = i3 % 2;
            return;
        }
        if (i2 != 4) {
            return;
        }
        z.k.s(227, 51, 5, 0, this.f3611h[this.f3612i % 2], 37, 26, 170);
        z.k.s(227, 51, 5, 0, this.f3611h[this.f3612i % 2], 37, 26, 170);
        z.k.s(227, 51, 5, 0, this.f3611h[this.f3612i % 2], 37, 26, 170);
        int i4 = this.f3612i + 1;
        this.f3612i = i4;
        this.f3612i = i4 % 2;
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9 = pt.f9191a;
        byte b2 = bArr[i2];
        if (b2 == 32) {
            if (pt.a()) {
                byte b3 = bArr[i2 + 2];
                byte b4 = bArr[i2 + 3];
                this.f3607d = b3 & 255;
                int i10 = 0;
                while (true) {
                    iArr = this.f3608e;
                    if (i10 >= iArr.length) {
                        break;
                    }
                    int i11 = this.f3607d;
                    if (i11 == iArr[i10][0]) {
                        if (i11 == 0) {
                            break;
                        }
                        this.f3606c = i10;
                        break;
                    }
                    i10++;
                }
                if (this.f3607d == 22) {
                    if ((b4 & 255) == 1) {
                        if (u0.b.f17342o == 1) {
                            z.k.s(227, -58, 2, 2, 1);
                            return;
                        } else {
                            z.k.s(227, -58, 2, 2, 2);
                            return;
                        }
                    }
                    return;
                }
                if ((b4 & 255) != 0) {
                    if (i10 < iArr.length) {
                        l0.b0.l0(iArr[i10][1], 0);
                        return;
                    }
                    return;
                } else {
                    if (i10 <= iArr.length) {
                        l0.b0.l0(iArr[this.f3606c][1], 1);
                        return;
                    }
                    return;
                }
            }
            return;
        }
        if (b2 == 47) {
            if (pt.a()) {
                d3(bArr[i2 + 2] & 255);
                return;
            }
            return;
        }
        if (b2 != 85) {
            if (b2 == 102 && pt.a() && pt.f9191a == 333) {
                d3(bArr[i2 + 2] & 255);
                return;
            }
            return;
        }
        if (i9 < 196941) {
            return;
        }
        int i12 = i2 + 2;
        byte b5 = bArr[i12];
        int i13 = i2 + 3;
        byte b6 = bArr[i13];
        byte b7 = bArr[i2 + 4];
        byte b8 = bArr[i2 + 5];
        byte b9 = bArr[i2 + 6];
        byte b10 = bArr[i2 + 7];
        byte b11 = bArr[i2 + 8];
        if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
            b5 = bArr[i13];
            b6 = bArr[i12];
        }
        int i14 = b5 & 255;
        if (i14 == 16) {
            st.z0(27, -2);
        } else if (i14 == 80) {
            st.z0(27, -3);
        } else if (i14 > 16 && i14 < 80) {
            st.z0(27, i14);
        }
        int i15 = b6 & 255;
        if (i15 == 16) {
            st.z0(28, -2);
        } else if (i15 == 80) {
            st.z0(28, -3);
        } else if (i15 > 16 && i15 < 80) {
            st.z0(28, i15);
        }
        st.z0(21, b7 & DhcpPacket.DHCP_DOMAIN_NAME & 255);
        int i16 = (b7 >> 4) & 15;
        switch (i16) {
            case 1:
                i5 = 0;
                i6 = 0;
                i4 = 1;
                break;
            case 2:
                i6 = 0;
                i4 = 1;
                i5 = 1;
                break;
            case 3:
                i4 = 0;
                i6 = 0;
                i5 = 1;
                break;
            case 4:
                i4 = 0;
                i5 = 1;
                i6 = i5;
                break;
            case 5:
                i5 = 0;
                i4 = 1;
                i6 = 1;
                break;
            case 6:
                i4 = 0;
                i5 = 0;
                i6 = 1;
                break;
            case 7:
                i4 = 1;
                i5 = i4;
                i6 = i5;
                break;
            default:
                i4 = 0;
                i5 = i4;
                i6 = i5;
                break;
        }
        st.z0(19, i4);
        st.z0(20, i5);
        st.z0(18, i6);
        st.z0(77, i16);
        st.z0(29, b8 & 3);
        st.z0(31, (b8 >> 2) & 3);
        st.z0(30, (b8 >> 4) & 3);
        st.z0(32, (b8 >> 6) & 3);
        st.z0(13, b9 & 1);
        st.z0(11, (b9 >> 1) & 1);
        st.z0(14, (b9 >> 2) & 1);
        st.z0(53, (b9 >> 4) & 1);
        st.z0(65, (b9 >> 5) & 1);
        st.z0(38, (b9 >> 6) & 1);
        st.z0(15, (b9 >> 7) & 1);
        st.z0(12, (b10 >> 0) & 3);
        st.z0(79, (b10 >> 2) & 1);
        st.z0(67, (b10 >> 3) & 1);
        if (!pt.a() || (i7 = bArr[i2 + 9] & 255) == 255) {
            return;
        }
        if (i7 > 40) {
            i8 = ((i7 > 90 ? 50 : i7 - 40) * 10) + 1000;
        } else {
            i8 = 1000 - ((40 - i7) * 10);
        }
        u0.d.A3(i8);
    }

    @Override // k0.nt
    public void W2() {
        if (pt.a()) {
            st.A(this.f3609f);
            y0.g.f18089d.a(this.f3610g, 1);
            y0.g.f18090e.a(this.f3610g, 1);
            w0.e.f17810a.a(this.f3609f, 1);
            w0.e.f17814e.a(this.f3609f, 1);
        }
        st.r0(this.f3613j);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 97) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 == 0) {
            if (pt.f9195c == 4) {
                z.k.s(227, 51, 5, iArr[0], this.f3611h[this.f3612i % 2], 37, 26, 170);
                z.k.s(227, 51, 5, iArr[0], this.f3611h[this.f3612i % 2], 37, 26, 170);
                z.k.s(227, 51, 5, iArr[0], this.f3611h[this.f3612i % 2], 37, 26, 170);
            } else {
                z.k.s(227, 51, 5, iArr[0], this.f3611h[this.f3612i % 2], 37, 27, 170);
                z.k.s(227, 51, 5, iArr[0], this.f3611h[this.f3612i % 2], 37, 27, 170);
                z.k.s(227, 51, 5, iArr[0], this.f3611h[this.f3612i % 2], 37, 27, 170);
            }
            int i3 = this.f3612i + 1;
            this.f3612i = i3;
            this.f3612i = i3 % 2;
            return;
        }
        if (i2 == 1003 && iArr != null && iArr.length > 0) {
            int[] iArr2 = new int[5];
            iArr2[0] = 227;
            iArr2[1] = -58;
            iArr2[2] = 2;
            iArr2[3] = 2;
            iArr2[4] = (byte) (iArr[0] != 0 ? 2 : 1);
            z.k.s(iArr2);
        }
    }

    public final void a3() {
        int[] iArr = new int[10];
        int i2 = 0;
        iArr[0] = 192;
        iArr[1] = 8;
        b3(iArr);
        int i3 = u0.b.D;
        if (i3 == 1) {
            int i4 = w0.d.f17792i;
            int i5 = w0.d.f17793j & 255;
            int i6 = w0.d.f17791h;
            if (i6 == 65536) {
                iArr[4] = 1;
            } else if (i6 == 65537) {
                iArr[4] = 2;
            } else if (i6 == 65538) {
                iArr[4] = 0;
            } else if (i6 == 0 || i6 == 1) {
                iArr[4] = 16;
            }
            iArr[5] = i4 & 255;
            iArr[6] = (i4 >> 8) & 255;
            iArr[7] = (i5 % 6) + 1;
            iArr[8] = 0;
            iArr[9] = 0;
        } else if (i3 != 4) {
            if (i3 == 8 || i3 == 9) {
                int i7 = u0.b.v3;
                iArr[4] = i7 & 255;
                iArr[5] = (i7 >> 8) & 255;
                int i8 = u0.b.u3;
                iArr[6] = i8 & 255;
                iArr[7] = (i8 >> 8) & 255;
                int i9 = u0.b.w3;
                iArr[8] = i9 / 60;
                iArr[9] = i9 % 60;
            }
        } else if (o0.e.H == 1) {
            iArr[4] = 0;
            iArr[5] = o0.e.B & 255;
            iArr[6] = o0.e.C & 255;
            int i10 = o0.e.f16789r;
            iArr[7] = i10 / BatchedScanSettings.MAX_INTERVAL_SEC;
            iArr[8] = (i10 % BatchedScanSettings.MAX_INTERVAL_SEC) / 60;
            iArr[9] = i10 % 60;
        } else {
            int i11 = o0.e.C;
            iArr[4] = i11 & 255;
            iArr[5] = (i11 >> 8) & 255;
            int i12 = o0.e.B;
            iArr[6] = i12 & 255;
            iArr[7] = (i12 >> 8) & 255;
            int i13 = o0.e.f16789r;
            iArr[8] = i13 / 60;
            iArr[9] = i13 % 60;
        }
        int[] iArr2 = new int[11];
        iArr2[0] = 227;
        while (i2 < 10) {
            int i14 = i2 + 1;
            iArr2[i14] = iArr[i2];
            i2 = i14;
        }
        z.k.s(iArr2);
    }

    public final void b3(int[] iArr) {
        if (iArr == null || iArr.length < 3) {
            return;
        }
        switch (u0.b.D) {
            case 1:
                iArr[2] = 1;
                iArr[3] = 1;
                break;
            case 2:
                iArr[2] = 11;
                iArr[3] = 0;
                break;
            case 3:
                iArr[2] = 11;
                iArr[3] = 0;
                break;
            case 4:
                int i2 = o0.e.H;
                if (i2 == 1) {
                    iArr[2] = 2;
                    iArr[3] = 16;
                } else if (i2 == 2) {
                    iArr[2] = 8;
                    iArr[3] = 17;
                } else if (i2 == 3) {
                    iArr[2] = 8;
                    iArr[3] = 17;
                }
                break;
            case 5:
                iArr[2] = 7;
                iArr[3] = 48;
                break;
            case 6:
                iArr[2] = 3;
                iArr[3] = 0;
                break;
            case 7:
                iArr[2] = 6;
                iArr[3] = 18;
                break;
            case 8:
            case 10:
                iArr[2] = 8;
                iArr[3] = 16;
                break;
            case 9:
            default:
                iArr[2] = 0;
                iArr[3] = 0;
                break;
        }
    }

    public final void c3() {
        int i2 = 0;
        int[] iArr = {196, 1, y0.f.C0};
        if (y0.f.f18050i == 1 || y0.f.C0 == 0) {
            iArr[2] = 128;
        }
        if (y0.f.C0 > 36) {
            iArr[2] = 36;
        }
        int[] iArr2 = new int[4];
        iArr2[0] = 227;
        while (i2 < 3) {
            int i3 = i2 + 1;
            iArr2[i3] = iArr[i2];
            i2 = i3;
        }
        z.k.s(iArr2);
    }

    public final void d3(int i2) {
        switch (i2) {
            case 1:
            case 2:
            case 3:
            case 9:
                o1.u.x0();
                if (i2 == 1) {
                    w0.f.J(0, 0);
                } else if (i2 == 2) {
                    w0.f.J(0, 65536);
                } else if (i2 == 3) {
                    w0.f.J(0, 65537);
                } else if (i2 == 9) {
                    w0.f.J(0, 65536);
                }
                break;
            case 4:
            case 5:
                if (i2 == 5) {
                    o1.u.i();
                } else {
                    o1.u.E();
                }
                break;
            case 6:
                if (pt.f9191a != 333) {
                    o1.u.q();
                } else {
                    o1.u.i();
                }
                break;
            case 7:
                if (pt.f9191a != 333) {
                    o1.u.j();
                } else {
                    o1.u.q();
                }
                break;
            case 8:
                o1.u.j();
                break;
            case 10:
                o1.u.i();
                break;
            case 14:
                o1.u.Z0();
                break;
            case 15:
                c.f.e().c(BluetoothClass.Device.PHONE_ISDN);
                break;
            case 17:
                if (h0.c.E != 5) {
                    h0.c.f2486b.h(0);
                } else {
                    h0.c.f2486b.h(1);
                }
                break;
            case 18:
                h0.c.f2486b.h(1);
                break;
        }
    }
}
