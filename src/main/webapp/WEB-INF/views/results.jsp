<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Job Listings</title>

    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #f7f7f7;
            margin: 0;
            padding: 0;
        }

        .job-container {
            max-width: 900px;
            margin: 40px auto;
            padding: 20px;
        }

        .job-card {
            position: relative;
            border: 1px solid #ddd;
            border-radius: 12px;
            padding: 20px;
            margin-bottom: 20px;
            background-color: #fff;
            box-shadow: 0 2px 6px rgba(0, 0, 0, 0.08);
            transition: box-shadow 0.2s ease;
        }

        .job-card:hover {
            box-shadow: 0 4px 12px rgba(0, 0, 0, 0.12);
        }

        .job-header {
            display: flex;
            justify-content: space-between;
            align-items: flex-start;
        }

        .job-title {
            font-size: 1.3em;
            font-weight: bold;
            color: #333;
            margin-bottom: 5px;
        }

        .employer {
            font-size: 1.1em;
            color: #555;
            margin-bottom: 5px;
        }

        .location {
            font-size: 0.95em;
            color: #777;
        }

        .job-logo img {
            width: 60px;
            height: 60px;
            object-fit: contain;
            border-radius: 8px;
        }

        .apply-section {
            margin-top: 15px;
            display: flex;
            justify-content: space-between;
            align-items: center;
        }

        .apply-link {
            background-color: #007bff;
            color: white;
            padding: 8px 16px;
            border-radius: 6px;
            text-decoration: none;
            transition: background-color 0.2s ease;
        }

        .apply-link:hover {
            background-color: #0056b3;
        }

        .more-details-btn {
            background-color: #28a745;
            color: white;
            border: none;
            padding: 8px 16px;
            border-radius: 6px;
            cursor: pointer;
            transition: background-color 0.2s ease;
        }

        .more-details-btn:hover {
            background-color: #1e7e34;
        }
    </style>
</head>

<body>
    <div class="job-container" id="jobContainer">
        <c:forEach var="job" items="${jobs}">
            <div class="job-card">
                <div class="job-header">
                    <div class="job-details">
                        <div class="job-title">${job.jobTitle}</div>
                        <div class="employer">${job.employerName}</div>
                        <div class="location">${job.jobLocation}</div>
                    </div>

                    <c:if test="${not empty job.employerLogo}">
                        <div class="job-logo">
                            <img src="${job.employerLogo}" alt="Logo" />
                        </div>
                    </c:if>
                </div>

                <div class="apply-section">
                    <a class="apply-link" href="${job.jobApplyLink}" target="_blank">Apply Now</a>
                    <button class="more-details-btn">More Details</button>
                </div>
            </div>
        </c:forEach>
    </div>
</body>
</html>
