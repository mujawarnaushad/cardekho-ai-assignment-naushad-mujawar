export interface Car {
    id: number;
    make: string;
    model: string;
    variantName: string;
    price: number;
    fuelType: string;
    mileage: number;
    safetyRating: number;
    bodyType: string;
    seatCount: number;
    imageUrl: string;
    year: number;
    primaryUsageFit: string;
    topPriorityFit: string;
}

export interface RecommendationRequest {
    budget: number;
    fuel: string;
    priority: string;
    usage: string;
    members: number;
    minYear?: number;
    maxYear?: number;
}

export interface RecommendationResponse {
    car: Car;
    score: number;
    reason: string;
}
