package n0;

import com.syu.jni.ToolsJni;
import module.sound.AudioDevice;
import module.sound.C32107;

/* JADX INFO: loaded from: classes2.dex */
public class x2 extends n0.a {

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f16614a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f16615b;

        public a(int i2) {
            this.f16615b = i2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (g.e.e() != this.f16615b) {
                l4.i(this);
                return;
            }
            int i2 = this.f16614a + 1;
            this.f16614a = i2;
            if (i2 >= 2) {
                this.f16614a = 0;
                float fP = o1.q0.p();
                u0.d.c0(o1.o0.a((int) fP, 0, 255));
                boolean z2 = y0.f.C0 >= 20;
                if (z2 || fP >= 90.0f) {
                    ToolsJni.cmd_31_fan_en(1);
                } else {
                    if (z2 || fP >= 85.0f) {
                        return;
                    }
                    ToolsJni.cmd_31_fan_en(0);
                }
            }
        }
    }

    private void U3() {
        l4.a(new a(g.e.e()));
    }

    @Override // n0.d4
    public void H3(AudioDevice audioDevice) {
        super.H3(audioDevice);
        if (audioDevice instanceof C32107) {
            audioDevice.L0(6, C32107.CHANNEL.DVD.f15227a);
            C32107.CHANNEL channel = C32107.CHANNEL.TV;
            audioDevice.L0(2, channel.f15227a);
            audioDevice.L0(3, channel.f15227a);
        }
    }

    @Override // n0.a, n0.d4
    public void L3() {
        k4.f16509c = "KERD";
        m1.a.f13559d = 273;
        h0.c.f2501i0 = 1;
    }

    @Override // n0.a, n0.d4
    public void X2() throws Throwable {
        super.X2();
        U3();
    }
}
