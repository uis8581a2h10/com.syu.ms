package k0;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.hardware.usb.UsbManager;
import android.net.ProxyProperties;
import android.net.dhcp.DhcpPacket;
import android.os.SystemProperties;
import app.App;
import util.log.LogType;

/* JADX INFO: loaded from: classes2.dex */
public class lr extends nt {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static int f7694w = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f7695b;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public g f7707n;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f7696c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f7697d = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 3}, new int[]{4, 4}, new int[]{7, 2}, new int[]{8, 12}, new int[]{9, 2}, new int[]{10, 12}, new int[]{11, 18}, new int[]{12, 26}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f7698e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public o1.g0 f7699f = new o1.g0(getClass().getSimpleName(), 32);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f7700g = 1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f7701h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Runnable f7702i = new a();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Runnable f7703j = new b();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f7704k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f7705l = 1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f7706m = 2;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Runnable f7708o = new c();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f7709p = -1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f7710q = -1;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f7711r = -1;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public String f7712s = ProxyProperties.LOCAL_EXCL_LIST;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Runnable f7713t = new d();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Runnable f7714u = new e();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Runnable f7715v = new f();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.b0.b(lr.this.f7703j);
            lr.this.f7701h = 5;
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            lr lrVar = lr.this;
            int i2 = lrVar.f7701h - 1;
            lrVar.f7701h = i2;
            if (i2 <= 0) {
                l0.b0.p0(lrVar.f7703j);
                lr.this.f7701h = 5;
                return;
            }
            z.k.s(227, 129, 1, u0.b.f17301a0);
            if (u0.b.f17301a0 == 1) {
                lr lrVar2 = lr.this;
                lrVar2.q3(lrVar2.f7699f.b(1, 1));
            }
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (y0.f.f18050i == 1 || y0.f.C0 == 0) {
                lr.this.f7705l = 0;
            } else {
                lr.this.f7705l = 1;
            }
            int i2 = u0.b.D;
            if (i2 == 8 || i2 == 9 || i2 == 10) {
                int i3 = u0.b.p3;
                if (i3 == 0) {
                    lr.this.f7706m = 0;
                } else if (i3 == 2) {
                    lr.this.f7706m = 1;
                } else {
                    lr.this.f7706m = 2;
                }
            } else {
                lr.this.f7706m = 2;
            }
            lr lrVar = lr.this;
            z.k.s(227, 193, 3, lrVar.f7704k, lrVar.f7706m, ((lrVar.f7705l << 6) & 64) | (y0.f.C0 & 63));
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i2;
            boolean z2;
            int iIntValue = 0;
            switch (h0.c.E) {
                case 0:
                case 6:
                default:
                    i2 = 0;
                    break;
                case 1:
                case 2:
                    i2 = 16;
                    break;
                case 3:
                    i2 = 18;
                    break;
                case 4:
                    i2 = 17;
                    break;
                case 5:
                    i2 = 20;
                    break;
            }
            boolean z3 = true;
            if (lr.this.f7709p != i2) {
                lr.this.f7709p = i2;
                z2 = true;
            } else {
                z2 = false;
            }
            String str = h0.c.f2515s;
            if (str != null) {
                try {
                    iIntValue = Integer.valueOf(str).intValue();
                } catch (Exception unused) {
                }
            }
            if (lr.this.f7711r != iIntValue) {
                lr.this.f7711r = iIntValue;
                z2 = true;
            }
            int i3 = lr.this.f7710q;
            int i4 = h0.c.C;
            if (i3 != i4) {
                lr.this.f7710q = i4;
                z2 = true;
            }
            if (lr.this.f7712s.equals(h0.c.f2498h)) {
                z3 = z2;
            } else {
                lr.this.f7712s = h0.c.f2498h;
                if (lr.this.f7712s == null) {
                    lr.this.f7712s = ProxyProperties.LOCAL_EXCL_LIST;
                    z3 = z2;
                }
            }
            if (z3) {
                lr lrVar = lr.this;
                lrVar.r3(lrVar.f7709p, lr.this.f7711r, lr.this.f7710q, lr.this.f7712s);
            }
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (a.i.r(o1.u.Y0())) {
                lr.this.a3((byte) 7, "NAVI");
                return;
            }
            int i2 = u0.b.D;
            if (i2 == 5) {
                lr.this.a3((byte) 6, "AUX");
                return;
            }
            if (i2 == 2) {
                switch (h0.c.E) {
                    case 0:
                        lr.this.a3((byte) 4, "蓝牙未连接");
                        break;
                    case 1:
                    case 6:
                        lr.this.a3((byte) 4, "蓝牙配对中");
                        break;
                    case 2:
                        lr.this.a3((byte) 4, "蓝牙已经链接");
                        break;
                    case 3:
                        lr.this.a3((byte) 4, "拨号中");
                        break;
                    case 4:
                        lr.this.a3((byte) 4, "来电...");
                        break;
                    case 5:
                        lr.this.a3((byte) 4, "通话中");
                        break;
                }
            }
            if (i2 == 3) {
                lr.this.a3((byte) 4, "蓝牙音乐");
                return;
            }
            if (i2 == 8) {
                lr.this.a3((byte) 2, u0.b.l3);
                return;
            }
            if (i2 == 9) {
                lr.this.a3((byte) 0, "Video");
                return;
            }
            if (i2 == 10) {
                lr.this.a3((byte) 0, "Media");
            } else if (i2 == 1) {
                lr.this.b3();
            } else if (u0.b.f17301a0 == 1) {
                lr.this.a3((byte) 0, "None");
            }
        }
    }

    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i2 = pt.f9191a;
            if (i2 == 5767623) {
                z.k.s(227, 226, 1, 2);
            } else {
                if (i2 != 7340486) {
                    return;
                }
                z.k.s(227, 226, 1, 1);
            }
        }
    }

    public class g extends BroadcastReceiver {
        public g() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            int i2;
            String action = intent.getAction();
            if (UsbManager.ACTION_USB_DEVICE_ATTACHED.equals(action)) {
                i2 = 1;
            } else {
                UsbManager.ACTION_USB_DEVICE_DETACHED.equals(action);
                i2 = 0;
            }
            lr lrVar = lr.this;
            if (lrVar.f7704k != i2) {
                lrVar.f7704k = i2;
                z.k.s(227, 193, 3, i2, lrVar.f7706m, ((lrVar.f7705l << 6) & 64) | (y0.f.C0 & 63));
            }
        }

        public /* synthetic */ g(lr lrVar, a aVar) {
            this();
        }
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void S2() {
        this.f7699f.a();
        u0.c.f17381m.a(this.f7702i, 1);
        ot otVar = this.f8513a;
        otVar.f8824a = new String[]{"com.syu.canbus"};
        otVar.f8828e = 1;
        otVar.f8829f = 1;
        otVar.f8830g = 0;
        otVar.f8832i = 1;
        st.A(this.f7715v);
        h0.d.f2525c.a(this.f7713t, 1);
        h0.d.f2523a.a(this.f7713t, 1);
        h0.d.f2530h.a(this.f7713t, 1);
        h0.d.f2528f.a(this.f7713t, 1);
        st.A(this.f7714u);
        if (pt.f9191a == 5767623) {
            this.f7707n = new g(this, null);
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction(UsbManager.ACTION_USB_DEVICE_ATTACHED);
            intentFilter.addAction(UsbManager.ACTION_USB_DEVICE_DETACHED);
            App.c().registerReceiver(this.f7707n, intentFilter);
            y0.g.f18089d.a(this.f7708o, 1);
            y0.g.f18090e.a(this.f7708o, 1);
            u0.c.f17386r.a(this.f7708o, 1);
            u0.c.f17369a.a(this.f7708o, 1);
        }
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        byte b2 = bArr[i2];
        if (b2 == 36) {
            byte b3 = bArr[i2 + 2];
            if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                st.z0(1, (b3 >> 7) & 1);
                st.z0(2, (b3 >> 6) & 1);
            } else {
                st.z0(1, (b3 >> 6) & 1);
                st.z0(2, (b3 >> 7) & 1);
            }
            st.z0(4, (b3 >> 5) & 1);
            st.z0(3, (b3 >> 4) & 1);
            st.z0(5, (b3 >> 3) & 1);
            st.z0(0, (b3 >> 2) & 1);
        }
        if (b2 == 48) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
            return;
        }
        if (b2 == 125) {
            int i4 = bArr[i2 + 2] & 255;
            if (i4 == 1) {
                if (SystemProperties.getInt("persist.fyt.leftrightlighttype", 0) == 0) {
                    int i5 = i2 + 3;
                    l0.c0.b((bArr[i5] >> 3) & 1, (bArr[i5] >> 4) & 1, 0);
                } else {
                    int i6 = i2 + 3;
                    l0.c0.a((bArr[i6] >> 3) & 1, (bArr[i6] >> 4) & 1, 0);
                }
                o1.x.C(pt.f9201f, 1049, new int[]{11, bArr[i2 + 3] & 255}, null, null);
                return;
            }
            if (i4 == 6) {
                o1.x[] xVarArr = pt.f9201f;
                int i7 = i2 + 3;
                o1.x.C(xVarArr, 1049, new int[]{12, (bArr[i7] >> 6) & 1}, null, null);
                o1.x.C(xVarArr, 1049, new int[]{3, (bArr[i7] >> 0) & 1}, null, null);
                o1.x.C(xVarArr, 1049, new int[]{4, (bArr[i2 + 4] >> 0) & 15}, null, null);
                return;
            }
            if (i4 == 8) {
                st.i(bArr[i2 + 3], bArr[i2 + 4], true, 540);
                this.f7698e = true;
                return;
            } else if (i4 != 3) {
                if (i4 != 4) {
                    return;
                }
                o1.x.C(pt.f9201f, 1049, new int[]{5, ((bArr[i2 + 6] & 255) | ((bArr[i2 + 7] << 8) & 65280)) / 10}, null, null);
                return;
            } else {
                int i8 = ((bArr[i2 + 3] & 255) | ((bArr[i2 + 4] << 8) & 65280)) / 100;
                st.z0(1031, i8);
                o1.x.C(pt.f9201f, 1049, new int[]{1, i8}, null, null);
                return;
            }
        }
        if (b2 == 40) {
            byte b4 = bArr[i2 + 2];
            st.z0(10, (b4 >> 7) & 1);
            st.z0(11, (b4 >> 6) & 1);
            st.z0(12, (b4 >> 5) & 1);
            st.z0(13, (b4 >> 4) & 1);
            st.z0(63, (b4 >> 3) & 1);
            st.z0(62, (b4 >> 2) & 1);
            st.z0(15, (b4 >> 1) & 1);
            st.z0(16, (b4 >> 0) & 1);
            int i9 = i2 + 3;
            byte b5 = bArr[i9];
            st.z0(18, (b5 >> 7) & 1);
            st.z0(19, (b5 >> 6) & 1);
            int i10 = b5 >> 5;
            st.z0(20, i10 & 1);
            st.z0(77, i10 & 7);
            st.z0(21, bArr[i9] & DhcpPacket.DHCP_DOMAIN_NAME);
            int i11 = i2 + 4;
            int i12 = bArr[i11] & 255;
            int i13 = i2 + 5;
            int i14 = bArr[i13] & 255;
            if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
                i12 = bArr[i13] & 255;
                i14 = bArr[i11] & 255;
            }
            if (i12 == 0) {
                st.z0(27, -2);
            } else if (i12 != 255) {
                st.z0(27, i12);
            } else {
                st.z0(27, -3);
            }
            if (i14 == 0) {
                st.z0(28, -2);
                return;
            } else if (i14 != 255) {
                st.z0(28, i14);
                return;
            } else {
                st.z0(28, -3);
                return;
            }
        }
        if (b2 == 41) {
            byte b6 = bArr[i2 + 2];
            byte b7 = bArr[i2 + 3];
            if (this.f7698e) {
                return;
            }
            st.i(b6, b7, false, 500);
            return;
        }
        switch (b2) {
            case 29:
                int i15 = i2 + 2;
                int i16 = bArr[i15] & 255;
                int i17 = i2 + 3;
                int i18 = bArr[i17] & 255;
                int i19 = i2 + 4;
                int i20 = bArr[i19] & 255;
                int i21 = i2 + 5;
                int i22 = bArr[i21] & 255;
                if (i16 == 0 && i18 == 0 && i20 == 0 && i22 == 0) {
                    u0.d.C2(0);
                } else if ((l0.c0.f13057g != i16 || l0.c0.f13058h != i18 || l0.c0.f13059i != i20 || l0.c0.f13060j != i22) && u0.b.f17342o == 0) {
                    u0.d.C2(1);
                    l0.c0.f13061k = 4;
                    l0.b0.b(l0.c0.f13062l);
                }
                l0.c0.f13057g = i16;
                l0.c0.f13058h = i18;
                l0.c0.f13059i = i20;
                l0.c0.f13060j = i22;
                u0.d.D2(l0.c0.V0(bArr[i15] & 255));
                u0.d.E2(l0.c0.V0(bArr[i17] & 255));
                u0.d.F2(l0.c0.V0(bArr[i19] & 255));
                u0.d.G2(l0.c0.V0(bArr[i21] & 255));
                break;
            case 30:
                u0.d.R2(l0.c0.V0(bArr[i2 + 2] & 255));
                u0.d.S2(l0.c0.V0(bArr[i2 + 3] & 255));
                u0.d.T2(l0.c0.V0(bArr[i2 + 4] & 255));
                u0.d.U2(l0.c0.V0(bArr[i2 + 5] & 255));
                break;
            case 31:
                if (f7694w == 1) {
                    int i23 = bArr[i2 + 2] & 255;
                    if (i23 == 1) {
                        p3("请系好安全带");
                        break;
                    } else if (i23 == 2) {
                        p3("请挂前进挡");
                        break;
                    }
                }
                break;
            case 32:
                byte b8 = bArr[i2 + 2];
                byte b9 = bArr[i2 + 3];
                this.f7696c = b8 & 255;
                int i24 = 0;
                while (true) {
                    iArr = this.f7697d;
                    if (i24 < iArr.length) {
                        int i25 = this.f7696c;
                        if (i25 != iArr[i24][0]) {
                            i24++;
                        } else if (i25 != 0) {
                            this.f7695b = i24;
                        }
                    }
                }
                int i26 = this.f7696c;
                if (i26 == 7) {
                    if ((b9 & 255) == 1) {
                        if (h0.c.E == 4) {
                            l0.b0.l0(18, 0);
                            l0.b0.l0(18, 1);
                        } else {
                            l0.b0.l0(2, 0);
                            l0.b0.l0(2, 1);
                        }
                    }
                } else if (i26 != 8) {
                    int i27 = b9 & 255;
                    if (i27 != 1) {
                        if (i27 == 0) {
                            int i28 = this.f7695b;
                            if (i28 < iArr.length && i28 != 255) {
                                l0.b0.l0(iArr[i28][1], 1);
                            }
                            this.f7695b = 255;
                        }
                    } else if (i24 < iArr.length) {
                        l0.b0.l0(iArr[i24][1], 0);
                    }
                } else if ((b9 & 255) == 1) {
                    int i29 = h0.c.E;
                    if (i29 == 3 || i29 == 4 || i29 == 5) {
                        l0.b0.l0(26, 0);
                        l0.b0.l0(26, 1);
                    } else {
                        l0.b0.l0(12, 0);
                        l0.b0.l0(12, 1);
                    }
                }
                break;
        }
    }

    @Override // k0.nt
    public void W2() {
        this.f7699f.j();
        u0.c.f17381m.d(this.f7702i);
        l0.b0.p0(this.f7703j);
        st.r0(this.f7715v);
        h0.d.f2525c.d(this.f7713t);
        h0.d.f2523a.d(this.f7713t);
        h0.d.f2530h.d(this.f7713t);
        h0.d.f2528f.d(this.f7713t);
        st.r0(this.f7714u);
        y0.g.f18089d.d(this.f7708o);
        y0.g.f18090e.d(this.f7708o);
        u0.c.f17386r.d(this.f7708o);
        u0.c.f17369a.d(this.f7708o);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 99) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 == 0) {
            z.k.s(227, 224, 2, iArr[0], iArr[1]);
        } else if (i2 == 1) {
            z.k.s(227, 144, 2, iArr[0], iArr[1]);
        } else {
            if (i2 != 2) {
                return;
            }
            q3(iArr[0]);
        }
    }

    public final void a3(byte b2, String str) {
        if (str == null) {
            str = ProxyProperties.LOCAL_EXCL_LIST;
        }
        byte[] bytes = str.getBytes();
        int[] iArr = new int[bytes.length + 5];
        iArr[0] = 227;
        iArr[1] = 192;
        iArr[2] = bytes.length + 2;
        iArr[3] = b2;
        iArr[4] = 0;
        for (int i2 = 0; i2 < bytes.length; i2++) {
            iArr[i2 + 5] = bytes[i2];
        }
        z.k.s(iArr);
    }

    public final void b3() {
        int i2 = w0.d.f17791h;
        if (i2 - 65536 != 0 && 1 != i2 - 65536 && 2 != i2 - 65536) {
            int i3 = w0.d.f17792i;
            z.k.s(227, 192, 4, 1, 16, (i3 >> 8) & 255, i3 & 255);
            return;
        }
        a.f.p().t(LogType.CANBUS, "DataRadio.sFreq --- " + w0.d.f17792i);
        int i4 = w0.d.f17792i / 10;
        z.k.s(227, 192, 4, 1, 0, (i4 >> 8) & 255, i4 & 255);
    }

    public final void p3(String str) {
        Intent intent = new Intent("com.syu.execute_tts");
        intent.putExtra("raw_text", str);
        intent.setPackage("com.syu.voice");
        App.c().startService(intent);
    }

    public final void q3(int i2) {
        f7694w = i2;
        st.z0(98, i2);
        int iB = this.f7699f.b(1, 1);
        int i3 = f7694w;
        if (iB != i3) {
            this.f7699f.g(1, i3);
        }
    }

    public final void r3(int i2, int i3, int i4, String str) {
        if (str == null) {
            return;
        }
        char[] charArray = str.toCharArray();
        int[] iArr = new int[charArray.length + 5];
        iArr[0] = -29;
        iArr[1] = -59;
        iArr[2] = (byte) (charArray.length + 2);
        iArr[3] = (i3 & 15) | ((i4 << 4) & 240);
        iArr[4] = (byte) i2;
        if (i2 == 1) {
            for (int i5 = 0; i5 < str.length(); i5++) {
                iArr[5 + i5] = (byte) charArray[i5];
            }
        }
        z.k.s(iArr);
    }
}
