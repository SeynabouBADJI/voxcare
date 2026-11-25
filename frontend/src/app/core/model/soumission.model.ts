// Ajoutez ceci dans article.service.ts (ou dans un fichier model séparé)
export interface SoumissionRequest {
  // Identité
  typeStructure: string;
  nom: string;
  prenom: string;
  email: string;
  telephone: string;
  nomStructure: string;
  ninea: string;
  consortium?: string;
  
  // Sujet
  domaineId: number;
  zoneNom: string;
  languesSouhaitees: string[];
  
  // Information
  resume: string;
  informationDetaillee: string;
}