package net.augustus.modules.modes.speed;

import net.augustus.events.EventMotion;
import net.augustus.events.EventMove;
import net.augustus.events.EventMoveEntity;
import net.augustus.events.EventMoveInput;
import net.augustus.modules.movement.Speed;
import net.augustus.utils.MoveUtil;

public class JumpSpeedMode extends SpeedMode {
   private boolean jumpPending;

   public JumpSpeedMode(String str, Speed speed) {
      super(str, speed);
   }

   @Override
   public void onEnable() {
      this.jumpPending = false;
   }

   @Override
   public void onDisable() {
      this.jumpPending = false;
   }

   @Override
   public void onPostUpdate() {
   }

   @Override
   public void onMotion(EventMotion event) {
   }

   @Override
   public void onMoveEntity(EventMoveEntity event) {
   }

   @Override
   public void onPreMoveInput(EventMoveInput event) {
   }

   @Override
   public void onJumpMove(EventMove event) {
      // Remember the start of the player's own jump so the air motion can be changed on the next tick.
      this.jumpPending = true;
   }

   @Override
   public void onPreUpdate() {
      if (!this.jumpPending) {
         return;
      }

      this.jumpPending = false;
      if (mc.thePlayer == null
         || mc.thePlayer.onGround
         || mc.thePlayer.isInWater()
         || mc.thePlayer.isInLava()
         || mc.thePlayer.isInWeb()
         || mc.thePlayer.isOnLadder()
         || mc.thePlayer.isRiding()
         || mc.thePlayer.capabilities.isFlying) {
         return;
      }

      // The takeoff tick stays vanilla, so the jump start is not flagged. From the first air tick
      // the launch motion is JumpMotion, like Scaffold's TowerMode Jump (0.42 = vanilla jump).
      double motionY = MoveUtil.getJumpMotion(this.speed.jumpMotion.getValue());
      mc.thePlayer.motionY = (motionY - 0.08) * 0.98;
   }
}
