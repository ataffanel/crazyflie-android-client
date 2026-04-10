/**
 *    ||          ____  _ __
 * +------+      / __ )(_) /_______________ _____  ___
 * | 0xBC |     / __  / / __/ ___/ ___/ __ `/_  / / _ \
 * +------+    / /_/ / / /_/ /__/ /  / /_/ / / /_/  __/
 *  ||  ||    /_____/_/\__/\___/_/   \__,_/ /___/\___/
 *
 * Copyright (C) 2013 Bitcraze AB
 *
 * Crazyflie Nano Quadcopter Client
 *
 * This program is free software; you can redistribute it and/or
 * modify it under the terms of the GNU General Public License
 * as published by the Free Software Foundation; either version 2
 * of the License, or (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program; if not, write to the Free Software
 * Foundation, Inc., 51 Franklin Street, Fifth Floor, Boston, MA  02110-1301, USA.
 *
 */

package se.bitcraze.crazyflie.lib.crtp;

import java.nio.ByteBuffer;

/**
 * Packet for communicating with the Crazyflie supervisor.
 * Used for arming/disarming brushless platforms.
 */
public class SupervisorCrtpPacket extends CrtpPacket {

    public static final int CHANNEL_COMMAND = 1;

    public static final byte CMD_ARM_SYSTEM = 0x01;

    private final byte mCommand;
    private final byte[] mData;

    /**
     * Create a supervisor command packet (channel 1).
     *
     * @param command the command byte (e.g. CMD_ARM_SYSTEM)
     * @param data payload bytes following the command
     */
    public SupervisorCrtpPacket(byte command, byte... data) {
        super(CHANNEL_COMMAND, CrtpPort.SUPERVISOR);
        this.mCommand = command;
        this.mData = data;
    }

    /**
     * Create an arm command packet.
     *
     * @param doArm true to arm, false to disarm
     */
    public static SupervisorCrtpPacket createArmPacket(boolean doArm) {
        return new SupervisorCrtpPacket(CMD_ARM_SYSTEM, (byte) (doArm ? 0x01 : 0x00));
    }

    @Override
    protected void serializeData(ByteBuffer buffer) {
        buffer.put(mCommand);
        if (mData != null && mData.length > 0) {
            buffer.put(mData);
        }
    }

    @Override
    protected int getDataByteCount() {
        return 1 + (mData != null ? mData.length : 0);
    }

    @Override
    public String toString() {
        return "SupervisorCrtpPacket: command: 0x" + String.format("%02X", mCommand);
    }
}
