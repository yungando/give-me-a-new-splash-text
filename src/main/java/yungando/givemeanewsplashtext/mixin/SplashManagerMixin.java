package yungando.givemeanewsplashtext.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.client.resources.SplashManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(SplashManager.class)
public class SplashManagerMixin {
  @ModifyExpressionValue(method = "getSplash", at = @At(value = "INVOKE", target = "Ljava/time/MonthDay;equals(Ljava/lang/Object;)Z"))
  private boolean disableSeasonalSplashes(boolean original) {
    return false;
  }
}
