import sqlite3
import uuid

def create_mock_db():
    # Create or connect to the SQLite database
    conn = sqlite3.connect('passports_init.db')
    cursor = conn.cursor()

    # Create Places table
    cursor.execute('''
    CREATE TABLE IF NOT EXISTS Places (
        id TEXT PRIMARY KEY,
        name TEXT NOT NULL,
        lat REAL NOT NULL,
        lon REAL NOT NULL,
        category TEXT NOT NULL,
        rarity TEXT NOT NULL,
        triggerRadius REAL NOT NULL,
        isUnlocked INTEGER NOT NULL DEFAULT 0
    )
    ''')

    # Create Pins table
    cursor.execute('''
    CREATE TABLE IF NOT EXISTS Pins (
        id TEXT PRIMARY KEY,
        placeId TEXT NOT NULL,
        localPhotoPath TEXT NOT NULL,
        timestamp INTEGER NOT NULL,
        FOREIGN KEY (placeId) REFERENCES Places (id)
    )
    ''')

    # Mock Data for Kochi, Kerala
    locations = [
        {
            "name": "Fort Kochi Beach",
            "lat": 9.9658,
            "lon": 76.2415,
            "category": "Beach",
            "rarity": "COMMON",
            "triggerRadius": 100.0
        },
        {
            "name": "Mattancherry Palace",
            "lat": 9.9582,
            "lon": 76.2594,
            "category": "Museum",
            "rarity": "RARE",
            "triggerRadius": 50.0
        },
        {
            "name": "Chinese Fishing Nets",
            "lat": 9.9675,
            "lon": 76.2427,
            "category": "Historic Monument",
            "rarity": "LEGENDARY",
            "triggerRadius": 30.0
        }
    ]

    # Insert locations
    for loc in locations:
        cursor.execute('''
        INSERT INTO Places (id, name, lat, lon, category, rarity, triggerRadius, isUnlocked)
        VALUES (?, ?, ?, ?, ?, ?, ?, 0)
        ''', (
            str(uuid.uuid4()),
            loc['name'],
            loc['lat'],
            loc['lon'],
            loc['category'],
            loc['rarity'],
            loc['triggerRadius']
        ))

    conn.commit()
    conn.close()
    print("Successfully generated passports_init.db")

if __name__ == "__main__":
    create_mock_db()
