/**
 * Function to fetch and display personalized college recommendations.
 * This is meant to be called from the student_dashboard.html.
 */
async function fetchCollegeRecommendations() {
    const listElement = document.getElementById('college-recommendations-list');
    if (!listElement) return;

    listElement.innerHTML = '<li>Searching for best-fit colleges...</li>';

    try {
        const response = await fetch('/api/colleges/recommendations');

        if (!response.ok) {
            listElement.innerHTML = '<li>Error loading college recommendations. Please refresh.</li>';
            return;
        }

        const data = await response.json();

        // Check if the response is an array of messages (error case) or colleges (success case)
        if (data.length > 0 && typeof data[0] === 'string') {
            // It's a message from the backend (e.g., "profile incomplete")
            listElement.innerHTML = `<li>${data[0]}</li>`;
        } else if (data.length > 0) {
            // Success: Array of College objects
            const html = data.map(college => `
                <div class="college-card">
                    <h4>${college.name} - ${college.courseOffered}</h4>
                    <p><strong>Location:</strong> ${college.location}</p>
                    <p><strong>Min Score:</strong> ${college.minCutOff}%</p>
                    <p><strong>Entrance:</strong> ${college.entranceExamRequired}</p>
                </div>
            `).join('');
            listElement.innerHTML = html;
        } else {
            listElement.innerHTML = '<li>No colleges found matching your current academic profile.</li>';
        }

    } catch (error) {
        console.error('Error fetching college recommendations:', error);
        listElement.innerHTML = '<li>Network error. Could not connect to the college guidance system.</li>';
    }
}

// Ensure these functions are called when the dashboard loads
document.addEventListener('DOMContentLoaded', () => {
    // Only run this logic on the dashboard page
    if (document.getElementById('college-recommendations-list')) {
        fetchCollegeRecommendations();
    }
});
