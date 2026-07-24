// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import java.io.Serializable;

class Province_Army implements Serializable
{
    private static final long serialVersionUID = 0L;
    private int iCivID;
    private int iArmy;
    private int iArmyWidth;
    
    protected Province_Army(final int nCivID, final int nArmy, final int nProvinceID) {
        this.iCivID = nCivID;
        this.setArmy(nArmy, nProvinceID);
    }
    
    protected final void updateArmyWidth_Just(final int nProvinceID) {
        try {
            CFG.glyphLayout.setText(CFG.fontArmy, "" + this.iArmy);
            this.iArmyWidth = (int)CFG.glyphLayout.width;
        }
        catch (IndexOutOfBoundsException ex) {
            CFG.game.addLoadArmiesWidth_ErrorIDs(nProvinceID);
            this.iArmyWidth = 1;
            if (CFG.LOGS) {
                CFG.exceptionStack(ex);
            }
        }
        catch (NullPointerException ex2) {
            CFG.game.addLoadArmiesWidth_ErrorIDs(nProvinceID);
            this.iArmyWidth = 1;
            if (CFG.LOGS) {
                CFG.exceptionStack(ex2);
            }
        }
        catch (IllegalStateException ex3) {
            CFG.game.addLoadArmiesWidth_ErrorIDs(nProvinceID);
            this.iArmyWidth = 1;
            if (CFG.LOGS) {
                CFG.exceptionStack(ex3);
            }
        }
        catch (IllegalArgumentException ex4) {
            CFG.game.addLoadArmiesWidth_ErrorIDs(nProvinceID);
            this.iArmyWidth = 1;
            if (CFG.LOGS) {
                CFG.exceptionStack(ex4);
            }
        }
    }
    
    protected final void updateArmyWidth(final int nValue) {
        try {
            CFG.glyphLayout.setText(CFG.fontArmy, "" + nValue);
            this.iArmyWidth = (int)CFG.glyphLayout.width;
        }
        catch (IndexOutOfBoundsException ex) {
            this.iArmyWidth = CFG.TEXT_HEIGHT * 2;
            if (CFG.LOGS) {
                CFG.exceptionStack(ex);
            }
        }
        catch (NullPointerException ex2) {
            this.iArmyWidth = CFG.TEXT_HEIGHT * 2;
            if (CFG.LOGS) {
                CFG.exceptionStack(ex2);
            }
        }
        catch (IllegalArgumentException ex3) {
            this.iArmyWidth = CFG.TEXT_HEIGHT * 2;
            if (CFG.LOGS) {
                CFG.exceptionStack(ex3);
            }
        }
        catch (IllegalStateException ex4) {
            this.iArmyWidth = CFG.TEXT_HEIGHT * 2;
            if (CFG.LOGS) {
                CFG.exceptionStack(ex4);
            }
        }
    }
    
    protected final void updateArmyWidth(final String nValue) {
        try {
            CFG.glyphLayout.setText(CFG.fontArmy, "" + nValue);
            this.iArmyWidth = (int)CFG.glyphLayout.width;
        }
        catch (IndexOutOfBoundsException ex) {
            this.iArmyWidth = CFG.TEXT_HEIGHT * 2;
            if (CFG.LOGS) {
                CFG.exceptionStack(ex);
            }
        }
        catch (NullPointerException ex2) {
            this.iArmyWidth = CFG.TEXT_HEIGHT * 2;
            if (CFG.LOGS) {
                CFG.exceptionStack(ex2);
            }
        }
        catch (IllegalArgumentException ex3) {
            this.iArmyWidth = CFG.TEXT_HEIGHT * 2;
            if (CFG.LOGS) {
                CFG.exceptionStack(ex3);
            }
        }
        catch (IllegalStateException ex4) {
            this.iArmyWidth = CFG.TEXT_HEIGHT * 2;
            if (CFG.LOGS) {
                CFG.exceptionStack(ex4);
            }
        }
    }
    
    protected final void updateArmyWidth(final float nValue) {
        try {
            CFG.glyphLayout.setText(CFG.fontArmy, "" + nValue);
            this.iArmyWidth = (int)CFG.glyphLayout.width;
        }
        catch (IndexOutOfBoundsException ex) {
            this.iArmyWidth = CFG.TEXT_HEIGHT * 2;
            if (CFG.LOGS) {
                CFG.exceptionStack(ex);
            }
        }
        catch (NullPointerException ex2) {
            this.iArmyWidth = CFG.TEXT_HEIGHT * 2;
            if (CFG.LOGS) {
                CFG.exceptionStack(ex2);
            }
        }
        catch (IllegalArgumentException ex3) {
            this.iArmyWidth = CFG.TEXT_HEIGHT * 2;
            if (CFG.LOGS) {
                CFG.exceptionStack(ex3);
            }
        }
        catch (IllegalStateException ex4) {
            this.iArmyWidth = CFG.TEXT_HEIGHT * 2;
            if (CFG.LOGS) {
                CFG.exceptionStack(ex4);
            }
        }
    }
    
    protected final int getCivID() {
        return this.iCivID;
    }
    
    protected final void setCivID(final int nCivID) {
        this.iCivID = nCivID;
    }
    
    protected final int getArmy() {
        return this.iArmy;
    }
    
    protected final void setArmy(final int nArmy, final int nProvinceID) {
        this.iArmy = Math.max(0, nArmy);
        this.updateArmyWidth_Just(nProvinceID);
    }
    
    protected int getArmyWidth() {
        return this.iArmyWidth;
    }
}
