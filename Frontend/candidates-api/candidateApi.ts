const BASE_URL = "http://localhost:8081/api/candidates";

export const CandidateAPI = {
addCandidate: async (payload: { name: string; role: string }) => {
const res = await fetch(`${BASE_URL}/apply`, {
method: "POST",
headers: { "Content-Type": "application/json" },
body: JSON.stringify(payload),
});

if (!res.ok) {
const text = await res.text();
throw new Error(text || "Failed to add candidate");}
return res.json();},

getAll: async () => {
const res = await fetch(BASE_URL);
if (!res.ok) throw new Error("Failed to load candidates");
return res.json();},

moveToNext: async (id: number, stage: string) => {
await fetch(`${BASE_URL}/${id}/move/${stage.toUpperCase()}`, {
method: "POST",
});},

reject: async (id: number) => {
await fetch(`${BASE_URL}/${id}/reject`, {
method: "POST",
});
},

getStageHistory: async (candidateId: number) => {
const res = await fetch(
`http://localhost:8081/api/candidate-history/${candidateId}`
);

if (!res.ok) throw new Error("Failed to fetch stage history");
return res.json();
},
};
