/**
 * Utility function to display messages on the front-end (instead of using alert()).
 * @param {string} elementId - The ID of the div to display the message in.
 * @param {string} message - The message content.
 * @param {boolean} isError - True for error (red), false for success (green).
 */
function displayMessage(elementId, message, isError) {
    const box = document.getElementById(elementId);
    if (box) {
        box.textContent = message;
        box.className = 'message-box ' + (isError ? 'message-error' : 'message-success');
        box.style.display = 'block';
    }
}

/**
 * Handles student registration via POST request to the Spring Boot API.
 */
async function handleRegistration(event) {
    event.preventDefault();
    const form = event.target;
    const formData = new FormData(form);
    const data = Object.fromEntries(formData.entries());

    // Convert academic score to a float type expected by the backend entity
    data.academicScore = parseFloat(data.academicScore);

    displayMessage('auth-message', 'Processing registration...', false);

    try {
        const response = await fetch('/api/students/register', {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json'
            },
            body: JSON.stringify(data)
        });

        const result = await response.json();

        if (response.ok) {
            displayMessage('auth-message', `Registration successful for ${result.username}! Please log in.`, false);
            // Switch back to login form and clear the registration form
            document.getElementById('register-form').style.display = 'none';
            document.getElementById('login-form').style.display = 'block';
            form.reset();
        } else {
            // Display error message from the backend
            displayMessage('auth-message', result.message || 'Registration failed due to an unknown server error.', true);
        }
    } catch (error) {
        console.error('Registration failed:', error);
        displayMessage('auth-message', 'Network error or server unreachable. Please check the console.', true);
    }
}

/**
 * Handles public notification fetching and rendering from the unsecured API endpoint.
 * @param {HTMLElement} targetElement - The element to render the notifications into.
 */
async function fetchNotifications(targetElement) {
    if (!targetElement) return;

    targetElement.innerHTML = '<p>Loading notifications...</p>';
    try {
        const response = await fetch('/notifications');
        const notifications = await response.json();

        if (response.ok && notifications.length > 0) {
            const html = notifications.map(n => `
                <div class="notification-card">
                    <h3>${n.title}</h3>
                    <p>${n.description}</p>
                    <p><strong>Exam Date:</strong> ${n.examDate || 'TBA'}</p>
                    <p><strong>Deadline:</strong> ${n.applicationDeadline || 'TBA'}</p>
                    <p><a href="${n.link}" target="_blank">Official Website</a></p>
                </div>
            `).join('');
            targetElement.innerHTML = html;
        } else {
            targetElement.innerHTML = '<p>No upcoming notifications available at this time.</p>';
        }

    } catch (error) {
        console.error('Error fetching notifications:', error);
        targetElement.innerHTML = '<p class="message-error">Could not load exam notifications.</p>';
    }
}


// --- Event Listeners and Initial Load ---
document.addEventListener('DOMContentLoaded', () => {
    // Logic for index.html (Authentication/Landing)
    if (document.getElementById('auth-form-container')) {
        // Attach registration handler to the registration form
        const registerForm = document.getElementById('register-form');
        if (registerForm) {
            registerForm.addEventListener('submit', handleRegistration);
        }

        // Toggle visibility between login and register forms
        document.getElementById('toggle-register')?.addEventListener('click', (e) => {
            e.preventDefault();
            document.getElementById('login-form').style.display = 'none';
            document.getElementById('register-form').style.display = 'block';
            document.getElementById('auth-message').style.display = 'none';
            document.getElementById('auth-form-container').querySelector('h2').textContent = 'Student Registration';
        });

        document.getElementById('toggle-login')?.addEventListener('click', (e) => {
            e.preventDefault();
            document.getElementById('register-form').style.display = 'none';
            document.getElementById('login-form').style.display = 'block';
            document.getElementById('auth-message').style.display = 'none';
            document.getElementById('auth-form-container').querySelector('h2').textContent = 'Student Login';
        });

        // Load public notifications on the landing page
        fetchNotifications(document.getElementById('notifications-list'));
    }
});