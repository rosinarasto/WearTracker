import React, { useEffect, useState } from 'react';
import { Box } from '@/components/ui/box';
import {Button, ButtonText} from '@/components/ui/button';
import { VStack } from '@/components/ui/vstack';
import { Text } from '@/components/ui/text';
import { Spinner } from '@/components/ui/spinner';
import { ScrollView } from '@/components/ui/scroll-view';
import { fetchGearsWithComponents, GearWithComponents } from '@/services/api-service';

export const GearListScreen = () => {
  const [gears, setGears] = useState<GearWithComponents[]>([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState<string | null>(null);

  useEffect(() => {
    loadGearsWithComponents();
  }, []);

  const loadGearsWithComponents = async () => {
    setLoading(true);
    setError(null);
    try {
      const data = await fetchGearsWithComponents();
      setGears(data);
    } catch (err) {
      setError(err instanceof Error ? err.message : 'Failed to load gears');
      console.error('Error loading gears:', err);
    } finally {
      setLoading(false);
    }
  };

  if (loading) {
    return (
        <VStack className="flex-1 justify-center items-center">
          <Spinner size="large" />
          <Text className="mt-4">Loading gears...</Text>
        </VStack>
    );
  }

  if (error) {
    return (
        <VStack className="flex-1 justify-center items-center p-4">
          <Text className="text-red-500 mb-4">{error}</Text>
          <Button onPress={loadGearsWithComponents}>
            <ButtonText>Retry</ButtonText>
          </Button>
        </VStack>
    );
  }

  return (
      <ScrollView className="flex-1 p-4">
        <VStack className="gap-4">
          <Text className="text-2xl font-bold mb-4">
            My Gears
          </Text>

          {gears.map((gear) => (
              <Box
                  key={gear.id}
                  className="border border-outline-300 rounded-lg p-4 mb-2"
              >
                <Text className="text-lg font-bold mb-3">
                  {gear.name}
                </Text>

                {gear.components && gear.components.length > 0 ? (
                    <VStack className="gap-2 pl-2">
                      <Text className="text-sm text-gray-600 mb-2">
                        Components ({gear.components.length}):
                      </Text>
                      {gear.components.map((component) => (
                          <Text key={component.id} className="text-sm">
                            • {component.name}
                          </Text>
                      ))}
                    </VStack>
                ) : (
                    <Text className="text-sm text-gray-500">
                      No components
                    </Text>
                )}
              </Box>
          ))}

          {gears.length === 0 && (
              <Text className="text-gray-500">
                No gears found
              </Text>
          )}
        </VStack>
      </ScrollView>
  );
};

export default GearListScreen;
