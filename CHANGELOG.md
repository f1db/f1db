## F1DB JSON Schema Changelog

### Version compatibility

| Version                | Schema Version                                                                                                                                                                                                                     |
|------------------------|------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| `>=` `v2027.0.0-beta1` | [`f1db.schema.json v7.0.0`](https://raw.githubusercontent.com/f1db/f1db/main/src/schema/v7.0.0/single/f1db.schema.json), [`f1db-*.schema.json v7.0.0 splitted`](https://github.com/f1db/f1db/tree/main/src/schema/v7.0.0/splitted) |
| `>=` `v2026.8.2`       | [`f1db.schema.json v6.5.0`](https://raw.githubusercontent.com/f1db/f1db/main/src/schema/v6.5.0/single/f1db.schema.json), [`f1db-*.schema.json v6.5.0 splitted`](https://github.com/f1db/f1db/tree/main/src/schema/v6.5.0/splitted) |
| `>=` `v2026.0.1`       | [`f1db.schema.json v6.4.0`](https://raw.githubusercontent.com/f1db/f1db/main/src/schema/v6.4.0/single/f1db.schema.json), [`f1db-*.schema.json v6.4.0 splitted`](https://github.com/f1db/f1db/tree/main/src/schema/v6.4.0/splitted) |
| `>=` `v2026.0.0.beta2` | [`f1db.schema.json v6.3.0`](https://raw.githubusercontent.com/f1db/f1db/main/src/schema/v6.3.0/single/f1db.schema.json), [`f1db-*.schema.json v6.3.0 splitted`](https://github.com/f1db/f1db/tree/main/src/schema/v6.3.0/splitted) |
| `>=` `v2025.13.0`      | [`f1db.schema.json v6.2.0`](https://raw.githubusercontent.com/f1db/f1db/main/src/schema/v6.2.0/single/f1db.schema.json), [`f1db-*.schema.json v6.2.0 splitted`](https://github.com/f1db/f1db/tree/main/src/schema/v6.2.0/splitted) |
| `>=` `v2025.6.0`       | [`f1db.schema.json v6.1.1`](https://raw.githubusercontent.com/f1db/f1db/main/src/schema/v6.1.1/single/f1db.schema.json), [`f1db-*.schema.json v6.1.1 splitted`](https://github.com/f1db/f1db/tree/main/src/schema/v6.1.1/splitted) |
| `>=` `v2025.0.3`       | [`f1db.schema.json v6.1.0`](https://raw.githubusercontent.com/f1db/f1db/main/src/schema/v6.1.0/single/f1db.schema.json), [`f1db-*.schema.json v6.1.0 splitted`](https://github.com/f1db/f1db/tree/main/src/schema/v6.1.0/splitted) |
| `>=` `v2025.0.2`       | [`f1db.schema.json v6.0.0`](https://raw.githubusercontent.com/f1db/f1db/main/src/schema/v6.0.0/single/f1db.schema.json), [`f1db-*.schema.json v6.0.0 splitted`](https://github.com/f1db/f1db/tree/main/src/schema/v6.0.0/splitted) |
| `>=` `v2024.19.0`      | [`f1db.schema.json v5.0.0`](https://raw.githubusercontent.com/f1db/f1db/main/src/schema/v5.0.0/single/f1db.schema.json), [`f1db-*.schema.json v5.0.0 splitted`](https://github.com/f1db/f1db/tree/main/src/schema/v5.0.0/splitted) |
| `>=` `v2024.0.0.beta2` | [`f1db.schema.json v4.1.0`](https://raw.githubusercontent.com/f1db/f1db/main/src/schema/v4.1.0/single/f1db.schema.json), [`f1db-*.schema.json v4.1.0 splitted`](https://github.com/f1db/f1db/tree/main/src/schema/v4.1.0/splitted) |
| `>=` `v2024.0.0.beta1` | [`f1db.schema.json v4.0.0`](https://raw.githubusercontent.com/f1db/f1db/main/src/schema/v4.0.0/single/f1db.schema.json), [`f1db-*.schema.json v4.0.0 splitted`](https://github.com/f1db/f1db/tree/main/src/schema/v4.0.0/splitted) |


### Changelog

### `v7.0.0`

- Circuit Names
    - Added `CircuitPreviousName` object with `name`, `fullName`, `yearFrom` and `yearTo` properties.
    - Added `circuitName` and `circuitFullName` properties to the `Race` object.
    - Changed the `previousNames` property of the `Circuit` object from an array of strings to an array of `CircuitPreviousName` objects.
- Sprint Fastest Laps
    - Added `sprintFastestLaps` property to the `Race` object.
    - Added `bestSprintStartingGridPosition`, `totalSprintRaceLaps` and `totalSprintFastestLaps` properties to the `Driver`, `SeasonDriver`, `Constructor`, `SeasonConstructor`, `EngineManufacturer`, `SeasonEngineManufacturer`, `TyreManufacturer` and `SeasonTyreManufacturer` objects.
- Leading Laps
    - Added `LeadingLap` object.
    - Added `leadingLaps` and `sprintLeadingLaps` properties to the `Race` object.
    - Added `lapsLed` property to the `RaceResult` object.
    - Added `totalRaceLapsLed` and `totalSprintRaceLapsLed` properties to the `Driver`, `SeasonDriver`, `Constructor`, `SeasonConstructor`, `EngineManufacturer`, `SeasonEngineManufacturer`, `TyreManufacturer` and `SeasonTyreManufacturer` objects.
- Added `constructorPoints` property to the `RaceResult` object.


### `v6.5.0`

- Added `sprintRaceLaps`, `sprintRaceDistance`, `sprintRaceScheduledLaps` and `sprintRaceScheduledDistance` properties to `Race` object.

### `v6.4.0`

- Added new `CircuitLayout` object.
- Added `layouts` property to `Circuit` object.
- Added `circuitLayoutId` property to `Race` object.

### `v6.3.0`

- Added new `bestSprintRaceResult`, `totalSprintRaceStarts` and `totalSprintRaceWins` properties to `Driver`, `Constructor`, `EngineManufacturer` and `TyreManufacturer` objects.
- Added new `bestSprintRaceResult`, `totalSprintRaceStarts` and `totalSprintRaceWins` properties to `SeasonDriver`, `SeasonConstructor`, `SeasonEngineManufacturer` and `SeasonTyreManufacturer` objects.
- Added new `championshipWon` property to `SeasonDriverStanding`, `SeasonConstructorStanding`, `RaceDriverStanding` and `RaceConstructorStanding` objects.


### `v6.2.0`

- Added `iocCode` (International Olympic Committee code) property to `Country` object.
- Changed Czech Republic to Czechia (`czechia`).
- Changed Macedonia to North Macedonia (`north-macedonia`).
- Changed Swaziland to Eswatini (`eswatini`).


### `v6.1.1`

- Fixed type of `turns` property from `number` to `integer` in `Circuit` and `Race` objects.


### `v6.1.0`

- Added `polePosition` property to `RaceResult` object.


### `v6.0.0`

- Added `direction`, `length` and `turns` properties to `Circuit` object.
- Added `direction` and `turns` properties to `Race` object (`courseLength` already exists).
- Added `driversChampionshipDecider` and `constructorsChampionshipDecider` properties to `Race` object.


### `v5.0.0`

- Added chassis and engine data.
- Added qualification position details (`qualificationPositionNumber` and `qualificationPositionText`) to race results and starting grid positions.
- Added total points statistic (`totalPoints`) to constructors and engine manufacturers.
- Added extensive season statistics for drivers, constructors, engine manufacturers and tyre manufacturers.
- Renamed `ConstructorPreviousNextConstructor` to `ConstructorChronology`
- Added explicit `positionDisplayOrder` to `DriverFamilyRelationship`, `ConstructorChronology`, `PracticeResult`, `QualifyingResult`, `StartingGridPosition`, `RaceResult`, `FastestLap`, `PitStop`, `DriverOfTheDayResult`, `RaceDriverStanding`, `RaceConstructorStanding`, `SeasonDriverStanding` and `SeasonConstructorStanding`.
