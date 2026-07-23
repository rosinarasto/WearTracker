// API Service for WearTracker Backend Integration
// Connects to backend running on localhost:8080

const API_BASE_URL = 'http://192.168.1.198:8080';

export interface Gear {
  id: number;
  name: string;
}

export interface Component {
  id: number;
  name: string;
  gearId: number;
}

export interface GearWithComponents extends Gear {
  components: Component[];
}

// Fetch all gears
export const fetchAllGears = async (): Promise<Gear[]> => {
  try {
    const response = await fetch(`${API_BASE_URL}/api/gears`);
    if (!response.ok) {
      throw new Error(`Failed to fetch gears: ${response.statusText}`);
    }
    const data = await response.json();
    return data;
  } catch (error) {
    console.error('Error fetching gears:', error);
    throw error;
  }
};

// Fetch components for a specific gear
export const fetchGearComponents = async (gearId: number): Promise<Component[]> => {
  try {
    const response = await fetch(`${API_BASE_URL}/api/components/${gearId}`);
    if (!response.ok) {
      throw new Error(`Failed to fetch components for gear ${gearId}: ${response.statusText}`);
    }
    const data = await response.json();
    return data;
  } catch (error) {
    console.error(`Error fetching components for gear ${gearId}:`, error);
    throw error;
  }
};

// Fetch all gears with their components
export const fetchGearsWithComponents = async (): Promise<GearWithComponents[]> => {
  try {
    const gears = await fetchAllGears();
    const gearsWithComponents = await Promise.all(
      gears.map(async (gear) => {
        const components = await fetchGearComponents(gear.id);
        return {
          ...gear,
          components,
        };
      })
    );
    return gearsWithComponents;
  } catch (error) {
    console.error('Error fetching gears with components:', error);
    throw error;
  }
};
