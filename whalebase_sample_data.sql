>> Creating your whale base table
CREATE TABLE IF NOT EXISTS whales (
    id TEXT PRIMARY KEY,
    scientific_name TEXT NOT NULL,
    common_names TEXT NOT NULL,
    length REAL NOT NULL,
    weight REAL NOT NULL,
    status TEXT NOT NULL,
    habitats TEXT NOT NULL
);

>> provided 20 samples
INSERT INTO whales VALUES ('123456','Balaenoptera musculus','Blue Whale|Giant Whale',24,150,'LEAST_CONCERN','Atlantic|Pacific');
INSERT INTO whales VALUES ('123457','Megaptera novaeangliae','Humpback Whale|Singer Whale',16,36,'VULNERABLE','Atlantic|Pacific');
INSERT INTO whales VALUES ('123458','Orcinus orca','Killer Whale|Orca',8,6,'LEAST_CONCERN','Arctic|Pacific');
INSERT INTO whales VALUES ('123459','Physeter macrocephalus','Sperm Whale|Cachalot',18,57,'VULNERABLE','Atlantic|Indian');
INSERT INTO whales VALUES ('123460','Delphinapterus leucas','Beluga|White Whale',5,1.5,'LEAST_CONCERN','Arctic|Coastal');
INSERT INTO whales VALUES ('123461','Balaenoptera physalus','Fin Whale|Rorqual',22,70,'VULNERABLE','Atlantic|Pacific');
INSERT INTO whales VALUES ('123462','Eschrichtius robustus','Gray Whale|Devil Fish',14,36,'ENDANGERED','Pacific|Coastal');
INSERT INTO whales VALUES ('123463','Balaenoptera acutorostrata','Minke Whale|Dwarf Rorqual',10,10,'LEAST_CONCERN','Atlantic|Pacific');
INSERT INTO whales VALUES ('123464','Balaenoptera borealis','Sei Whale|Saddleback Whale',20,50,'ENDANGERED','Atlantic|Indian');
INSERT INTO whales VALUES ('123465','Balaenoptera musculus','Blue Whale Junior|Little Giant',23,100,'LEAST_CONCERN','Atlantic|Pacific');
INSERT INTO whales VALUES ('123466','Balaenoptera physalus','Fin Whale Junior|Rorqual Young',21,65,'VULNERABLE','Atlantic|Pacific');
INSERT INTO whales VALUES ('123467','Megaptera novaeangliae','Humpback Whale Young|Singer Junior',15,34,'VULNERABLE','Atlantic|Pacific');
INSERT INTO whales VALUES ('123468','Orcinus orca','Killer Whale Young|Orca Baby',7.5,5.5,'LEAST_CONCERN','Arctic|Pacific');
INSERT INTO whales VALUES ('123469','Delphinapterus leucas','Beluga Young|White Whale Baby',5.2,1.6,'LEAST_CONCERN','Arctic|Coastal');
INSERT INTO whales VALUES ('123470','Physeter macrocephalus','Sperm Whale Junior|Cachalot Young',17.5,55,'VULNERABLE','Atlantic|Indian');
INSERT INTO whales VALUES ('123471','Eschrichtius robustus','Gray Whale Young|Devil Fish Baby',13.5,35,'ENDANGERED','Pacific|Coastal');
INSERT INTO whales VALUES ('123472','Balaenoptera acutorostrata','Minke Whale Junior|Dwarf Rorqual Baby',9.8,9.5,'LEAST_CONCERN','Atlantic|Pacific');
INSERT INTO whales VALUES ('123473','Balaenoptera borealis','Sei Whale Junior|Saddleback Whale Baby',19.5,48,'ENDANGERED','Atlantic|Indian');
INSERT INTO whales VALUES ('123474','Balaenoptera musculus','Blue Whale Baby|Giant Baby',22.5,95,'LEAST_CONCERN','Atlantic|Pacific');
INSERT INTO whales VALUES ('123475','Balaenoptera physalus','Fin Whale Baby|Rorqual Mini',20.5,60,'VULNERABLE','Atlantic|Pacific');
