// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.util.ArrayList;
import java.util.List;

class EditorManager
{
    private List<Editor> lEditors;
    protected static int SHIFT_ARMY;
    protected static int SHIFT_PORT;
    protected static int LEVEL_OF_PORT;
    protected static int PROVINCE_PIXMAP;
    protected static int PROVINCE_CONTINENTS;
    protected static int PROVINCE_REGIONS;
    protected static int WASTELAND;
    protected static int TERRAIN_TYPE;
    protected static int NEIGHBORING_PROVINCES;
    protected static int GROWTH_RATE;
    protected static int PROVINCE_MAP_REGIONS;
    private int inUseID;
    
    protected EditorManager() {
        this.lEditors = new ArrayList<Editor>();
        this.inUseID = -1;
    }
    
    private final int addEditor(final Editor nEditor) {
        this.lEditors.add(nEditor);
        return this.lEditors.size() - 1;
    }
    
    protected final void draw(final SpriteBatch oSB) {
        if (this.inUseID >= 0) {
            this.lEditors.get(this.inUseID).draw(oSB);
        }
    }
    
    protected final boolean keyDown(final int keycode) {
        if (this.inUseID >= 0) {
            this.lEditors.get(this.inUseID).keyDown(keycode);
            return true;
        }
        return false;
    }
    
    protected final boolean keyUp(final int keycode) {
        if (this.inUseID >= 0) {
            this.lEditors.get(this.inUseID).keyUp(keycode);
            return true;
        }
        return false;
    }
    
    protected void touchDown(final int screenX, final int screenY, final int pointer, final int button) {
        if (this.inUseID >= 0) {
            this.lEditors.get(this.inUseID).touchDown(screenX, screenY, pointer, button);
        }
    }
    
    protected void touchDragged(final int screenX, final int screenY, final int pointer) {
        if (this.inUseID >= 0) {
            this.lEditors.get(this.inUseID).touchDragged(screenX, screenY, pointer);
        }
    }
    
    protected void touchUp(final int screenX, final int screenY, final int pointer, final int button) {
        if (this.inUseID >= 0) {
            this.lEditors.get(this.inUseID).touchUp(screenX, screenY, pointer, button);
        }
    }
    
    protected final void resetInUseEditors() {
        for (int i = 0; i < this.lEditors.size(); ++i) {
            this.lEditors.get(i).setInUse(false);
        }
        this.inUseID = -1;
    }
    
    protected final void setInUse(final Editors eEditor) {
        switch (eEditor) {
            case eTERRAINS: {
                if (EditorManager.TERRAIN_TYPE < 0) {
                    EditorManager.TERRAIN_TYPE = this.addEditor(new Editor_TerrainType());
                }
                this.inUseID = EditorManager.TERRAIN_TYPE;
                break;
            }
            case eSHIFT_ARMY: {
                if (EditorManager.SHIFT_ARMY < 0) {
                    EditorManager.SHIFT_ARMY = this.addEditor(new Editor_ShiftArmy());
                }
                this.inUseID = EditorManager.SHIFT_ARMY;
                break;
            }
            case eSHIFT_PORT: {
                if (EditorManager.SHIFT_PORT < 0) {
                    EditorManager.SHIFT_PORT = this.addEditor(new Editor_ShiftPort());
                }
                this.inUseID = EditorManager.SHIFT_PORT;
                break;
            }
            case eLEVEL_OF_PORT: {
                if (EditorManager.LEVEL_OF_PORT < 0) {
                    EditorManager.LEVEL_OF_PORT = this.addEditor(new Editor_LevelOfPort());
                }
                this.inUseID = EditorManager.LEVEL_OF_PORT;
                break;
            }
            case ePROVINCE_TEXTURE: {
                if (EditorManager.PROVINCE_PIXMAP < 0) {
                    EditorManager.PROVINCE_PIXMAP = this.addEditor(new Editor_ProvinceTexture());
                }
                this.lEditors.get(EditorManager.PROVINCE_PIXMAP).setInUse(true);
                this.inUseID = EditorManager.PROVINCE_PIXMAP;
                break;
            }
            case ePROVINCE_CONTINENTS: {
                if (EditorManager.PROVINCE_CONTINENTS < 0) {
                    EditorManager.PROVINCE_CONTINENTS = this.addEditor(new Editor_Continents());
                }
                this.inUseID = EditorManager.PROVINCE_CONTINENTS;
                break;
            }
            case ePROVINCE_REGIONS: {
                if (EditorManager.PROVINCE_REGIONS < 0) {
                    EditorManager.PROVINCE_REGIONS = this.addEditor(new Editor_Regions());
                }
                this.inUseID = EditorManager.PROVINCE_REGIONS;
                break;
            }
            case ePROVINCE_MAP_REGIONS: {
                if (EditorManager.PROVINCE_MAP_REGIONS < 0) {
                    EditorManager.PROVINCE_MAP_REGIONS = this.addEditor(new Editor_MapRegions());
                }
                this.inUseID = EditorManager.PROVINCE_MAP_REGIONS;
                break;
            }
            case eGROWTH_RATE: {
                if (EditorManager.GROWTH_RATE < 0) {
                    EditorManager.GROWTH_RATE = this.addEditor(new Editor_GrowthRate());
                }
                this.inUseID = EditorManager.GROWTH_RATE;
                break;
            }
            case eNEIGHBORING_PROVINCES: {
                if (EditorManager.NEIGHBORING_PROVINCES < 0) {
                    EditorManager.NEIGHBORING_PROVINCES = this.addEditor(new Editor_NeighboringProvinces());
                }
                this.inUseID = EditorManager.NEIGHBORING_PROVINCES;
                break;
            }
        }
    }
    
    static {
        EditorManager.SHIFT_ARMY = -1;
        EditorManager.SHIFT_PORT = -1;
        EditorManager.LEVEL_OF_PORT = -1;
        EditorManager.PROVINCE_PIXMAP = -1;
        EditorManager.PROVINCE_CONTINENTS = -1;
        EditorManager.PROVINCE_REGIONS = -1;
        EditorManager.WASTELAND = -1;
        EditorManager.TERRAIN_TYPE = -1;
        EditorManager.NEIGHBORING_PROVINCES = -1;
        EditorManager.GROWTH_RATE = -1;
        EditorManager.PROVINCE_MAP_REGIONS = -1;
    }
}
